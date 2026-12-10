public class Pattern1 {
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5; j++) {
                System.out.print(" * ");
            }
            System.out.println();
        }

        System.out.println("----------------");

        for (int k = 1; k <= 5; k++) {
            for (int l = 1; l <= k; l++) {
                System.out.print(" * ");
            }
            System.out.println();
        }

        System.out.println("----------------");

        for (int m = 1; m <= 5; m++) {
            for (int n = 1; n <= 5 - m + 1; n++) {
                System.out.print(" * ");
            }
            System.out.println();
        }

        System.out.println("----------------");

        for (int o = 1; o <= 5; o++) {
            for (int p = 1; p <= 5; p++) {
                System.out.print(" ");
            }
            for (int q = 1; q <= 5; q++) {
                System.out.print(" * ");
            }
            System.out.println();
        }

        System.out.println("----------------");

        for (int r = 1; r <= 5; r++) {
            for (int s = 1; s <= r; s++) {
                System.out.print(" ");
            }
            for (int t = 1; t <= 5; t++) {
                System.out.print(" * ");
            }
            System.out.println();
        }

        System.out.println("----------------");

        for (int u = 1; u <= 5; u++) {
            for (int v = 1; v <= 5 - u + 1; v++) {
                System.out.print(" ");
            }
            for (int w = 1; w <= 5; w++) {
                System.out.print(" * ");
            }
            System.out.println();
        }

        System.out.println("----------------");

        for (int a = 1; a <= 5; a++) {
            for (int b = 1; b <= 5 - a + 1; b++) {
                System.out.print(" ");
            }
            for (int c = 1; c <= a; c++) {
                System.out.print("*");
            }
            System.out.println();
        }
        for (int d = 1; d <= 5; d++) {
            for (int e = 1; e <= d; e++) {
                System.out.print(" ");
            }
            for (int f = 1; f <= 5 - d + 1; f++) {
                System.out.print("*");
            }
            System.out.println();
        }

        System.out.println("----------------");

        for (int a = 1; a <= 5; a++) {
            for (int b = 1; b <= 5 - a + 1; b++) {
                System.out.print(" ");
            }
            for (int c = 1; c <= a; c++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        for (int d = 1; d <= 5; d++) {
            for (int e = 1; e <= d; e++) {
                System.out.print(" ");
            }
            for (int f = 1; f <= 5 - d + 1; f++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        System.out.println("----------------");

        for (int g = 1; g <= 5; g++) {
            for (int h = 1; h <= 2 * g - 1; h++) {
                System.out.print(" * ");
            }
            System.out.println();
        }

        System.out.println("----------------");

        for (int ab = 1; ab <= 5; ab++) {
            for (int cd = 1; cd <= 2 * (5 - ab + 1) - 1; cd++) {
                System.out.print(" * ");
            }
            System.out.println();
        }

        System.out.println("----------------");

        for (int ef = 1; ef <= 5; ef++) {
            for (int gh = 1; gh <= 5; gh++) {
                if (ef == 1 || gh == 1 || ef == 5 || gh == 5) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }

    }
}
