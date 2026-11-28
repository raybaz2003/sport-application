import subprocess
import sys
import webbrowser

url = 'https://universitelibrebruxelles-my.sharepoint.com/:x:/g/personal/nico_janke_ulb_be/EUIQR7zEn7pPrNkLohiSIiMBCk5eGlBnZMtcEaXBcF6Nbg?e=1CXVYM'


# Définir le nom de votre branche
votre_branche = sys.argv[1]

GREEN = '\033[92m'
RED = '\033[91m'
BLUE = '\033[94m'
RESET = '\033[0m'


# Fonction pour exécuter une commande git avec écho
def git_command(command):
    print(f"{GREEN}{command}{RESET}")
    result = subprocess.run(command, shell=True, capture_output=True, text=True)
    if result.stdout:
        print(result.stdout)
    if result.stderr:
        print(f"{RED}{result.stderr}{RESET}")
    return result


def branche_existe_distant(nom_branche):
    # Vérifie si la branche existe sur le dépôt distant
    result = subprocess.run(['git', 'ls-remote', '--heads', 'origin', nom_branche], capture_output=True, text=True)
    return bool(result.stdout.strip())


try:
    if not branche_existe_distant(votre_branche):
        print(f"{RED}La branche distante '{votre_branche}' n'existe pas.{RESET}")
        exit(1)

    while True:
        # Étape 1: Synchroniser sa version du main avec la version distante
        git_command("git checkout main")
        pull_result_main = git_command("git pull")

        # Étape 2: Allez sur votre branche
        git_command(f"git checkout {votre_branche}")

        # Étape 3: Commit et push votre avancée sur cette branche (pas de commande ici)

        # Étape 4: Vérifier qu'il n'y a pas de problème avec les tests

        # Étape 5: Merge le main dans votre branche
        git_command("git merge main")

        # Vérification des conflits
        if subprocess.run("git diff --quiet", shell=True).returncode != 0:
            print(
                f"{RED}Erreur: des conflits ont été détectés lors du merge. Veuillez résoudre les conflits et réessayer.{RESET}")
            print(f"{BLUE}Pour résoudre ces conflits, appuyez sur CTRL + K, puis cliquez sur \'Resolve\'.{RESET}")
            exit(1)

        # Étape 8: Vérifier que rien de nouveau n'a été ajouté dans le main entretemps.
        git_command("git checkout main")
        pull_result = git_command("git pull")

        # Vérifiez si 'Already up to date.' n'est pas dans le résultat du pull; si c'est le cas, il y a eu des changements
        if "Already up to date." not in pull_result.stdout:
            print(f"De nouveaux changements ont été importés depuis le main, retour à une étape antérieure...")
            continue  # Si des changements ont été détectés, recommencez la boucle
        else:
            break  # Aucun changement détecté, on peut sortir de la boucle

    # Étape 9: Merge votre branche dans le main
    git_command(f"git merge {votre_branche}")
    git_command("git push")

except subprocess.CalledProcessError as e:
    print(f"Une erreur s'est produite : {e}")

# Ouvrir l'URL dans un navigateur web
webbrowser.open(url)
