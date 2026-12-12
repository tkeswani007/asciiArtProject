import java.util.Scanner;

class BannerData {
    String[] fontRows = {
        "XXXXX   X   XXXX  XXXXX XXXX  XXXXX XXXXX XXXXX X   X XXXXX XXXXX X   X X     X X X X   X  XXX  XXXXX  XXX  XXXX  XXXXX XXXXX X   X X   X X   X X   X X   X XXXXX                          X X    X         X               X XXXXX  XXXX  XXXX    X    X      X  X   X  XX                      XX    XXX        XXXX    X                                        XXX    X   XXXX  XXXXX X   X XXXXX  XXXX XXXXX XXXXX XXXXX ",
        "XXX X X   X X   X X     X   X X     X     X     X   X   X      X  X X   X     XX XX XX  X X   X X   X X   X X   X X       X   X   X X   X X   X  X X   X X     X                          XXXXX   X         X      XXXX     X X   X  X    X   X    X           X  X  X    X    X X   XXX   XXX  X  X  X   X  XXXX X       X    X  X X   X X   X X  X  X   X XXXX  X   X  XX       X    X  X   X X     X        X  X   X X   X ",
        "X X X XXXXX XXXX  X     X   X XXXX  XXX   X  XX XXXXX   X      X  X     X     X   X X X X X   X XXXXX X X X XXXX  XXXXX   X   X   X X   X X X X   X     X     X         XXXXX              X X    X   XXX   XXX   X       XXX XXXXX XXXX   XXXX XXXX    X      X  XXX     X   X X X X   X X   X XXX    XXXX  X    XXXX  XXXXX  X  X X   X X X X  XX    X X    X   X   X X X      X   XXX  XXXXX XXXX  XXXX   XXX  XXXXX XXXXX ",
        "X X X X   X X   X X     X   X X     X     X   X X   X   X   X  X  X X   X     X   X X  XX X   X X     X  XX X X       X   X   X   X  X X  XX XX  X X    X    X                       XXX  XXXXX       X X   X  X  X      X  X X      X        X X  X    X   X  X  X X     X   X X X X   X X   X X         X  X       X    X    X  X  X X  XX XX  XX     X    X    X   X   X    X        X     X     X X   X   X   X   X     X ",
        "XXXXX X   X XXXX  XXXXX XXXX  XXXXX X     XXXXX X   X XXXXX XXXX  X   X XXXXX X   X X   X  XXX  X      XXXX X  X  XXXXX   X   XXXXX   X   X   X X   X   X   XXXXX             XXXXX  XXX   X X    X   XXXX  XXX    XXXX   XXX XXXXX  X     XXXX X  X    X    XX   X   X XXXXX X X X X   X  XXX  X         X  X    XXXX    XXX  XXXX   X   X   X X  X    X   XXXX   XXX  XXXXX XXXXX XXXX      X XXXX  XXXX   X    XXXXX XXXXX "
    };
}

class AsciiRenderer extends BannerData {
    Scanner inputScanner = new Scanner(System.in);
    String userText = "";
    char menuChoice;

    void showMenu() {
        clearConsole();
        System.out.println("------ Ascii Art Menu -----");
        System.out.println("1. Print Character (A-Z , a-z)");
        System.out.println("2. Print Character (0-9)");
        System.out.println("3. Print Character (@ , ! , # , - , _ , . , Space)");
        System.out.println("4. Print Multi Word with Limit(20 Characters)");
        System.out.println("5. Print Multi Word with No Limit");
        char selection = inputScanner.nextLine().charAt(0);

        if (selection == '1') {
            System.out.println("Enter Character (A-Z , a-z)");
            userText = inputScanner.nextLine();
            for (int i = 0; i < userText.length(); i++) {
                int code = (int) userText.charAt(i);
                if (!((code >= 65 && code <= 90) || (code >= 97 && code <= 122))) {
                    System.out.println("Invalid character: " + userText.charAt(i) + ". Please enter only alphabet characters.");
                    System.exit(0);
                }
            }
            printLetters(userText);
            promptNextAction();
        } else if (selection == '2') {
            System.out.println("Enter AlphaNumeric Value (0-9)");
            userText = inputScanner.nextLine();
            for (int i = 0; i < userText.length(); i++) {
                int code = (int) userText.charAt(i);
                if (!(code >= 48 && code <= 57)) {
                    System.out.println("Invalid character: " + userText.charAt(i) + ". Please enter only alphanumeric characters.");
                    System.exit(0);
                }
            }
            printDigits(userText);
            promptNextAction();
        } else if (selection == '3') {
            System.out.println("Enter Character (@ , ! , # , - , _ , . , Space)  -- ");
            userText = inputScanner.nextLine();
            for (int i = 0; i < userText.length(); i++) {
                int code = (int) userText.charAt(i);
                if (!(code == 64 || code == 32 || code == 45 || code == 95 || code == 46 || code == 35 || code == 33)) {
                    System.out.println("Invalid character: " + userText.charAt(i) + ". Please enter only Special characters.");
                    System.exit(0);
                }
            }
            printSymbols(userText);
            promptNextAction();
        } else if (selection == '4') {
            System.out.println("Enter Multi Word with Limit(20 Characters) -- ");
            userText = inputScanner.nextLine();
            if (userText.length() > 20) {
                System.out.println("String is too long. Please enter a string with 20 characters or less.");
                System.exit(0);
            }
            printBoundedText(userText);
            promptNextAction();
        } else if (selection == '5') {
            System.out.println("Enter Multi Word with No Limit");
            userText = inputScanner.nextLine();
            printUnboundedText(userText);
            promptNextAction();
        }
    }

    void clearConsole() {
        try {
            new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
        } catch (Exception ex) {
        }
    }

    void printLetters(String text) {
        for (int row = 0; row < fontRows.length; row++) {
            for (int idx = 0; idx < text.length(); idx++) {
                int charOffset;
                int code = (int) text.charAt(idx);
                if ((code >= 65 && code <= 90) || (code >= 97 && code <= 122)) {
                    charOffset = code - 64;
                } else {
                    System.out.println("Invalid character: " + text.charAt(idx) + ". Please enter only Alphabet characters.");
                    break;
                }
                int startCol = charOffset * 6;
                for (int col = startCol; col < startCol + 6; col++) {
                    System.out.print(fontRows[row].charAt(col));
                }
            }
            System.out.println();
        }
    }

    void printDigits(String text) {
        for (int row = 0; row < fontRows.length; row++) {
            for (int idx = 0; idx < text.length(); idx++) {
                int charOffset;
                int code = (int) text.charAt(idx);
                if (code >= 48 && code <= 57) {
                    charOffset = 59 + code - 48;
                } else {
                    System.out.println("Invalid character: " + text.charAt(idx) + ". Please enter only alphanumeric characters.");
                    charOffset = -1;
                    break;
                }
                int startCol = charOffset * 6;
                for (int col = startCol; col < startCol + 6; col++) {
                    System.out.print(fontRows[row].charAt(col));
                }
            }
            System.out.println();
        }
    }

    void printSymbols(String text) {
        for (int row = 0; row < fontRows.length; row++) {
            for (int idx = 0; idx < text.length(); idx++) {
                int charOffset;
                int code = (int) text.charAt(idx);
                if (code == 64) {
                    charOffset = 0;
                } else if (code == 32) {
                    charOffset = 27;
                } else if (code == 45) {
                    charOffset = 28;
                } else if (code == 95) {
                    charOffset = 29;
                } else if (code == 46) {
                    charOffset = 30;
                } else if (code == 35) {
                    charOffset = 31;
                } else if (code == 33) {
                    charOffset = 32;
                } else {
                    System.out.println("Invalid character: " + text.charAt(idx) + ". Please enter only Special characters.");
                    break;
                }
                int startCol = charOffset * 6;
                for (int col = startCol; col < startCol + 6; col++) {
                    System.out.print(fontRows[row].charAt(col));
                }
            }
            System.out.println();
        }
    }

    void printBoundedText(String text) {
        for (int row = 0; row < fontRows.length; row++) {
            for (int idx = 0; idx < text.length(); idx++) {
                int charOffset;
                int code = (int) text.charAt(idx);
                if (code == 32) {
                    charOffset = 27;
                } else if (code == 45) {
                    charOffset = 28;
                } else if (code == 95) {
                    charOffset = 29;
                } else if (code == 46) {
                    charOffset = 30;
                } else if (code == 35) {
                    charOffset = 31;
                } else if (code == 33) {
                    charOffset = 32;
                } else if (code >= 48 && code <= 57) {
                    charOffset = 59 + code - 48;
                } else {
                    charOffset = code - 64;
                }
                int startCol = charOffset * 6;
                for (int col = startCol; col < startCol + 6; col++) {
                    System.out.print(fontRows[row].charAt(col));
                }
            }
            System.out.println();
        }
    }

    void printUnboundedText(String text) {
        int chunkStart = 0;
        int chunkEnd = Math.min(20, text.length());
        while (chunkStart < text.length()) {
            for (int row = 0; row < fontRows.length; row++) {
                for (int idx = chunkStart; idx < chunkEnd; idx++) {
                    int charOffset;
                    int code = (int) text.charAt(idx);
                    if (code == 32) {
                        charOffset = 27;
                    } else if (code == 45) {
                        charOffset = 28;
                    } else if (code == 95) {
                        charOffset = 29;
                    } else if (code == 46) {
                        charOffset = 30;
                    } else if (code == 35) {
                        charOffset = 31;
                    } else if (code == 33) {
                        charOffset = 32;
                    } else if (code >= 48 && code <= 57) {
                        charOffset = 59 + code - 48;
                    } else {
                        charOffset = code - 64;
                    }
                    int startCol = charOffset * 6;
                    for (int col = startCol; col < startCol + 6; col++) {
                        System.out.print(fontRows[row].charAt(col));
                    }
                }
                System.out.println();
            }
            System.out.println("\n");
            chunkStart = chunkEnd;
            chunkEnd = Math.min(chunkEnd + 20, text.length());
        }
    }

    void promptNextAction() {
        System.out.println("\n\nWhat do you want ? ");
        System.out.println("1. Main Menu");
        System.out.println("2. Exit");
        char nextChoice = inputScanner.nextLine().charAt(0);
        if (nextChoice == '1') {
            showMenu();
        } else {
            System.exit(0);
        }
    }
}

public class asciiArtProject {
    public static void main(String[] args) {
        AsciiRenderer renderer = new AsciiRenderer();
        renderer.showMenu();
    }
}