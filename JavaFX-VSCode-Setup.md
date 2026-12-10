# JavaFX Setup in VS Code

## Install and open the project

1. Install **JDK 25** and the **Extension Pack for Java** in VS Code.
2. Open the entire lab folder in VS Code. The Explorer should show `pom.xml` and `ShapesMediaApp.java` at the top level.
3. Run `java -version` and `javac -version` in the integrated terminal. Use **Java: Configure Java Runtime** from the Command Palette if VS Code or Maven is using an older JDK.
4. Let VS Code import the Maven project. Maven downloads JavaFX Controls and Media on the first import. The Maven setup supplies the libraries used during editing and compilation.

## Set your JavaFX SDK path

1. Download and extract the **JavaFX 27.0.1 SDK** for your operating system and CPU architecture. The extracted SDK's `lib` folder must contain both `javafx.controls.jar` and `javafx.media.jar`. [OpenJFX setup and SDK download](https://openjfx.io/openjfx-docs/)
2. Open **.vscode/launch.json** and find **Run JavaFX**. In `vmArgs`, replace the instructor's path after `--module-path` with the full path to **your** SDK's `lib` folder. Keep the escaped quotes and the comma-separated list of modules.
3. Save the file. For example, if your extracted SDK is in `C:/Users/Student/Downloads/javafx-sdk-27.0.1`, the setting is

```json
"vmArgs": "--module-path \"C:/Users/Student/Downloads/javafx-sdk-27.0.1/lib\" --add-modules javafx.controls,javafx.media"
```

## Check your setup

1. Open and save [CoordinateHouse.java](CoordinateHouse.java) so it is the active editor tab.
2. In **Run and Debug**, choose **Run JavaFX** and press **F5**. A window showing a house and sun should open. Close it before continuing.
3. Use the [coordinate handout](JavaFX_XY_Coordinates_Handout.docx) to see how the shapes are positioned. The house checks that JavaFX opens. Check audio playback separately once your lab controls are implemented.
4. Complete [the lab](CMP129-Week-13-14-Lab-01.md) in `ShapesMediaApp.java`. When your class is ready to run, make that file the active editor tab and use **Run JavaFX** again. The supplied [sample.wav](media/sample.wav) is a short test tone you may use for the assignment.

## Troubleshooting

| If you see | Check |
| --- | --- |
| Red underlines under JavaFX imports | Open the whole project folder and let the Maven import finish. If needed, run **Java: Clean Java Language Server Workspace** in VS Code. |
| `Module javafx.media not found` | Check that the launcher points at the extracted SDK's `lib` folder and that `javafx.media.jar` is in that folder. |
| `IllegalAccessError` involving `com.sun.media` | Select **Run JavaFX** and make sure `vmArgs` includes `--add-modules javafx.controls,javafx.media`. Use the same JavaFX version in the SDK and Maven. |
| `JavaFX runtime components are missing` | Run the open Java file using the repository's **Run JavaFX** configuration in **Run and Debug**. |
| Java 25 or class version error | Check the JDK selected by VS Code and the one used by Maven. Both need JDK 25 or later. |
| Media file cannot be opened | Check the filename, including its extension and capitalization, against the actual file in `media/`. Use a local media file supported by JavaFX. |
