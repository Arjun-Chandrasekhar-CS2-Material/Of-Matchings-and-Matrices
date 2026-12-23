# Of Matchings and Matrices

In this project you will write two recursive methods. One of them will be used for solving sudoku puzzles, and one of them will be used for calculating matrix determinants.

Here is the [project writeup](https://docs.google.com/document/d/1-93Kry8e9AWKysZ3T1amNYkJEmQTzuVXX9zzemwOY7U/edit?usp=sharing).

## Code to Write

Fill in the `determinant` method in `Matrix.java` and the `maxBasePairs` and `maxBasePairsHelper` methods in RNAFolding.java. Additionally, add the two custom tests that you came up with on the [in-class worksheet](https://docs.google.com/document/d/1AUIViz7wok61q0LVdO_ROENJ7w4K7FXLHZhq-xUzflA/edit?usp=sharing) to `MatrixTest.java` and `RnaFoldingTest.java`.

## Unit Testing

To test the functionality of your code, type the following in the console and press enter:
```
gradle test
```

## Running Without Unit Testing

Sometimes a test won't pass, and you don't understand why. In these situations, it can be helpful to run the code without testing it.
Perhaps you want to add print statements to the code that output the values of variables for the sake of troubleshooting. There is a
`main` method inside of the class `Main.java` that is empty. You can add any code here that you want. In order to compile and run that main method in the terminal, execute this command:
```
bash run.bash
```
This command still uses `gradle`, so you'll see a message about the build succeeding before seeing any output from your
code. Of course, this assumes your code has no syntax errors and successfully compiles. It cannot run if it cannot compile.

## Saving your work

Changes to files in a GitHub codespace are saved within that codespace automatically, but they are not saved to your repository automatically. You will only be able to see the changes in the codespace itself and not within the associated repository, but codespaces eventually get deleted after being inactive for too long. To save your work permanently, you need to commit and push your changes using command line `git` commands. This will present a bit of a technical hurdle, but hopefully you will become used to it in time.

```
git add *
git commit -m "Updated code"
git push
```

If these three commands do not all succeed, then your code is not in the repository yet. If any of these commands give errors indicating that the code cannot be added, committed, or pushed, then let me know so that I can help.
