class Main {
    public static void main(String[] args) {
        int[] roots = findQuadraticRoots(1, -6, 8);
        if (roots != null) {
            System.out.println("Корни уравнения: x1 = " + roots[0] + ", x2 = " + roots[1]);
            verifyVieta(roots[0], roots[1], 1, -6, 8);
        } else {
            System.out.println("Целые корни не найдены");
        }
    }
    public static int[] findQuadraticRoots(int a, int b, int c) {
        for (int i = -8; i <= 8; i++) {
            for (int j = -8; j <= 8; j++) {
                if (i + j == -b && i * j == c) {
                    int[] roots = {i, j};
                    return roots;
                }
            }
        }
        return null;
    }
    public static void verifyVieta(int x1, int x2, int a, int b, int c) {
        System.out.println("Проверка по теореме Виета:");
        System.out.println(x1 + " + " + x2 + " = " + (x1 + x2)+ " (должно быть: -b/a = "+ (-b/a)+")");
        System.out.println(x1 + " * " + x2 + " = " + (x1 * x2)+ " (должно быть: c/a = " + c/a+")");
    }
}