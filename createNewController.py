import os
import io
import sys

new_controller_name = sys.argv[1]
uncapitalized_controller_name = new_controller_name[0].lower() + new_controller_name[1:]
# Define the names of the files to be created
viewController_filename = new_controller_name + "ViewController.java"
controller_filename = new_controller_name + "Controller.java"
listener_filename = new_controller_name + "Listener.java"

# Define the content of each file
viewController_content = f"""package ulb.views.viewcontrollers;

import ulb.views.listeners.{new_controller_name}Listener;

public class {new_controller_name}ViewController {{
    private {new_controller_name}Listener listener;

    public void setListener({new_controller_name}Listener listener) {{
        this.listener = listener;
    }}
}}
"""

controller_content = f"""package ulb.controllers;

import ulb.controllers.core.ControllerListener;
import ulb.views.listeners.{new_controller_name}Listener;
import ulb.views.viewcontrollers.{new_controller_name}ViewController;

public class {new_controller_name}Controller implements {new_controller_name}Listener {{
    private final ControllerListener mainController;
    private final {new_controller_name}ViewController {uncapitalized_controller_name}ViewController;

    public {new_controller_name}Controller({new_controller_name}ViewController {uncapitalized_controller_name}ViewController, ControllerListener mainController) {{
        this.mainController = mainController;
        this.{uncapitalized_controller_name}ViewController = {uncapitalized_controller_name}ViewController;
        this.{uncapitalized_controller_name}ViewController.setListener(this);
    }}
}}
"""

listener_content = f"""package ulb.views.listeners;

public interface {new_controller_name}Listener {{
}}
"""


# Function to create a file and write content to it
def create_file(directory, filename, content):
    os.makedirs(directory, exist_ok=True)
    filepath = os.path.join(directory, filename)
    if not os.path.exists(filepath):
        with io.open(filepath, 'w', encoding='utf8') as file:
            file.write(content)
    else:
        print(f"File {filepath} already exists. Skipping.")


def check_path(path):
    if os.path.exists(path):
        print(f"Path {path} already exists. Exiting.")
        sys.exit(1)


# Check if the files already exist
check_path(f"./src/main/java/ulb/views/viewcontrollers/{viewController_filename}")
check_path(f"./src/main/java/ulb/controllers/{controller_filename}")
check_path(f"./src/main/java/ulb/views/listeners/{listener_filename}")

# Create the files
create_file("./src/main/java/ulb/views/viewcontrollers", viewController_filename, viewController_content)
create_file("./src/main/java/ulb/controllers", controller_filename, controller_content)
create_file("./src/main/java/ulb/views/listeners", listener_filename, listener_content)
