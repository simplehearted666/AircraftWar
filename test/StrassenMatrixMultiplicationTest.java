import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StrassenMatrixMultiplicationTest {

    private StrassenMatrixMultiplication strassen;

    @BeforeEach
    void setUp() {
        strassen = new StrassenMatrixMultiplication();
    }

    // ====================== multiply() 方法测试 ======================
    @Test
    void multiply_1x1Matrices() {
        int[][] A = {{5}};
        int[][] B = {{3}};
        int[][] expected = {{15}};
        assertArrayEquals(expected, strassen.multiply(A, B));
    }

    @Test
    void multiply_2x2Matrices() {
        int[][] A = {
                {1, 2},
                {3, 4}
        };
        int[][] B = {
                {5, 6},
                {7, 8}
        };
        int[][] expected = {
                {19, 22},
                {43, 50}
        };
        assertArrayEquals(expected, strassen.multiply(A, B));
    }

    @Test
    void multiply_4x4Matrices() {
        int[][] A = {
                {1, 2, 3, 4},
                {5, 6, 7, 8},
                {9, 10, 11, 12},
                {13, 14, 15, 16}
        };
        int[][] B = {
                {16, 15, 14, 13},
                {12, 11, 10, 9},
                {8, 7, 6, 5},
                {4, 3, 2, 1}
        };
        int[][] expected = {
                {80, 70, 60, 50},
                {240, 214, 188, 162},
                {400, 358, 316, 274},
                {560, 502, 444, 386}
        };
        assertArrayEquals(expected, strassen.multiply(A, B));
    }

    @Test
    void multiply_ZeroMatrix() {
        int[][] A = {
                {1, 2},
                {3, 4}
        };
        int[][] B = {
                {0, 0},
                {0, 0}
        };
        int[][] expected = {
                {0, 0},
                {0, 0}
        };
        assertArrayEquals(expected, strassen.multiply(A, B));
    }


    // ====================== add() 方法测试 ======================
    @Test
    void add_2x2Matrices() {
        int[][] A = {
                {1, 2},
                {3, 4}
        };
        int[][] B = {
                {5, 6},
                {7, 8}
        };
        int[][] expected = {
                {6, 8},
                {10, 12}
        };
        assertArrayEquals(expected, strassen.add(A, B));
    }

    @Test
    void add_1x1Matrices() {
        int[][] A = {{5}};
        int[][] B = {{3}};
        int[][] expected = {{8}};
        assertArrayEquals(expected, strassen.add(A, B));
    }

    @Test
    void add_NegativeValues() {
        int[][] A = {
                {-1, -2},
                {-3, -4}
        };
        int[][] B = {
                {1, 2},
                {3, 4}
        };
        int[][] expected = {
                {0, 0},
                {0, 0}
        };
        assertArrayEquals(expected, strassen.add(A, B));
    }

    // ====================== sub() 方法测试 ======================
    @Test
    void sub_2x2Matrices() {
        int[][] A = {
                {5, 6},
                {7, 8}
        };
        int[][] B = {
                {1, 2},
                {3, 4}
        };
        int[][] expected = {
                {4, 4},
                {4, 4}
        };
        assertArrayEquals(expected, strassen.sub(A, B));
    }

    @Test
    void sub_1x1Matrices() {
        int[][] A = {{5}};
        int[][] B = {{3}};
        int[][] expected = {{2}};
        assertArrayEquals(expected, strassen.sub(A, B));
    }

    @Test
    void sub_NegativeResult() {
        int[][] A = {
                {1, 2},
                {3, 4}
        };
        int[][] B = {
                {5, 6},
                {7, 8}
        };
        int[][] expected = {
                {-4, -4},
                {-4, -4}
        };
        assertArrayEquals(expected, strassen.sub(A, B));
    }

    // ====================== split() 和 join() 方法测试 ======================
    @Test
    void splitAndJoin_4x4Matrix() {
        int[][] original = {
                {1, 2, 3, 4},
                {5, 6, 7, 8},
                {9, 10, 11, 12},
                {13, 14, 15, 16}
        };

        int[][] A11 = new int[2][2];
        int[][] A12 = new int[2][2];
        int[][] A21 = new int[2][2];
        int[][] A22 = new int[2][2];

        // 分割矩阵
        strassen.split(original, A11, 0, 0);
        strassen.split(original, A12, 0, 2);
        strassen.split(original, A21, 2, 0);
        strassen.split(original, A22, 2, 2);

        // 验证分割结果
        assertArrayEquals(new int[][]{{1, 2}, {5, 6}}, A11);
        assertArrayEquals(new int[][]{{3, 4}, {7, 8}}, A12);
        assertArrayEquals(new int[][]{{9, 10}, {13, 14}}, A21);
        assertArrayEquals(new int[][]{{11, 12}, {15, 16}}, A22);

        // 创建新矩阵并合并
        int[][] reconstructed = new int[4][4];
        strassen.join(A11, reconstructed, 0, 0);
        strassen.join(A12, reconstructed, 0, 2);
        strassen.join(A21, reconstructed, 2, 0);
        strassen.join(A22, reconstructed, 2, 2);

        // 验证合并结果
        assertArrayEquals(original, reconstructed);
    }

    @Test
    void splitAndJoin_2x2Matrix() {
        int[][] original = {
                {1, 2},
                {3, 4}
        };

        int[][] A11 = new int[1][1];
        int[][] A12 = new int[1][1];
        int[][] A21 = new int[1][1];
        int[][] A22 = new int[1][1];

        // 分割矩阵
        strassen.split(original, A11, 0, 0);
        strassen.split(original, A12, 0, 1);
        strassen.split(original, A21, 1, 0);
        strassen.split(original, A22, 1, 1);

        // 验证分割结果
        assertArrayEquals(new int[][]{{1}}, A11);
        assertArrayEquals(new int[][]{{2}}, A12);
        assertArrayEquals(new int[][]{{3}}, A21);
        assertArrayEquals(new int[][]{{4}}, A22);

        // 创建新矩阵并合并
        int[][] reconstructed = new int[2][2];
        strassen.join(A11, reconstructed, 0, 0);
        strassen.join(A12, reconstructed, 0, 1);
        strassen.join(A21, reconstructed, 1, 0);
        strassen.join(A22, reconstructed, 1, 1);

        // 验证合并结果
        assertArrayEquals(original, reconstructed);
    }

    // ====================== 边界条件测试 ======================
    @Test
    void multiply_LargeMatrix_8x8() {
        int n = 8;
        int[][] A = new int[n][n];
        int[][] B = new int[n][n];

        // 填充矩阵 A 和 B
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                A[i][j] = i + j;
                B[i][j] = i - j;
            }
        }

        // 计算预期结果（使用标准矩阵乘法）
        int[][] expected = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                for (int k = 0; k < n; k++) {
                    expected[i][j] += A[i][k] * B[k][j];
                }
            }
        }

        // 使用Strassen算法计算结果
        int[][] result = strassen.multiply(A, B);

        // 验证结果
        assertArrayEquals(expected, result);
    }




}