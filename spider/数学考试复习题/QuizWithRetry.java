package 数学考试复习题;

import java.util.ArrayList;
import java.util.Scanner;

import java.util.Collections;

class Question {
    String question;      // 题目内容
    String[] options;     // 选项
    char correctAnswer;   // 正确答案

    public Question(String question, String[] options, char correctAnswer) {
        this.question = question;
        this.options = options;
        this.correctAnswer = correctAnswer;
    }

    public void display(int questionNumber) {
        System.out.println("第 " + questionNumber + " 题：");
        System.out.println(question);
        for (int i = 0; i < options.length; i++) {
            System.out.println((char) ('A' + i) + ". " + options[i]);
        }
    }
}

public class QuizWithRetry {
    public static void main(String[] args) {
        ArrayList<Question> questions = new ArrayList<>();

        // 添加完整的 20 道题目
        questions.add(new Question("1. 设命题 P：今天下雨，Q：我在家。则命题“今天不下雨或者我在家”可符号化是？",
                new String[]{"¬P ∧ Q", "¬P ∨ Q", "P ∨ ¬Q", "P ∧ ¬Q"}, 'B'));
        questions.add(new Question("2. 已知 P 为真，Q 为假，则 P → Q 的值为？",
                new String[]{"真", "假", "无法确定", "以上都不对"}, 'B'));
        questions.add(new Question("3. 对于命题 P、Q，P ∧ Q 为假当且仅当？",
                new String[]{"P 为假，Q 为真", "P 为假，Q 为假", "P 为真，Q 为假或 P 为假，Q 为真", "P 为假或 Q 为假"}, 'D'));
        questions.add(new Question("4. 设 P：2 + 2 = 4, Q：3 + 3 = 6, 则 P ↔ Q 的值为？",
                new String[]{"真", "假", "无法确定", "以上都不对"}, 'A'));
        questions.add(new Question("5. 设集合 A = {1, 2}, B = {a, b}，则 A × B 中的元素个数为？",
                new String[]{"2", "4", "6", "8"}, 'B'));
        questions.add(new Question("6. 已知集合 A = {x | x² - 5x + 6 = 0}, B = {2, 3, 4}，那么 A 与 B 的关系是？",
                new String[]{"A = B", "A ⊂ B", "A ⊃ B", "A 与 B 无关系"}, 'B'));
        questions.add(new Question("7. 设集合 A = {1, 2, 3}, R = {<1, 1>, <2, 2>, <3, 3>, <1, 2>} 是 A 上的关系，则 R 是？",
                new String[]{"自反的", "反自反的", "对称的", "反对称的"}, 'B'));
        questions.add(new Question("8. 设 R 是集合 A 上的关系，若对于任意 x, y ∈ A，当 <x, y> ∈ R 时，必有 <y, x> ∈ R，则 R 具有？",
                new String[]{"自反性", "对称性", "反自反性", "反对称性"}, 'B'));
        questions.add(new Question("9. 设集合 A = {a, b, c}, R = {<a, b>, <b, a>, <c, c>}，则 R 的逆关系 R⁻¹ 为？",
                new String[]{"{<a, b>, <b, a>, <c, c>}", "{<b, a>, <a, b>, <c, c>}", "{<a, c>, <c, a>, <b, b>}", "{<c, a>, <a, c>, <b, b>}"}, 'B'));
        questions.add(new Question("10. 设 R 是集合 A 上的关系，若对于任意 x ∈ A，都有 <x, x> ∉ R，则 R 是？",
                new String[]{"自反的", "反自反的", "对称的", "反对称的"}, 'B'));
        questions.add(new Question("11. 设集合 A = {1, 2, 3}, R = {<1, 2>, <2, 3>, <1, 3>}，则 R 是？",
                new String[]{"自反的", "对称的", "传递的", "反自反的"}, 'C'));
        questions.add(new Question("12. 设集合 A = {1, 2, 3}, B = {a, b, c}, 函数 f: A → B, f(1) = a, f(2) = b, f(3) = b, 则 f 是？",
                new String[]{"单射", "满射", "双射", "既不是单射也不是满射"}, 'D'));
        questions.add(new Question("13. 设 f: R → R, f(x) = x³，则 f 是？",
                new String[]{"单射", "满射", "双射", "既不是单射也不是满射"}, 'C'));
        questions.add(new Question("14. 设 A = {1, 2, 3, 4}, B = {a, b, c, d, e}, 从 A 到 B 的关系 f = {<1, a>, <2, b>, <3, c>, <4, d>}，以下说法正确的是？",
                new String[]{"f 是函数", "f 不是函数，因为 A 中的元素 4 在 B 中的对应元素 d 不唯一", "f 不是函数，因为 A 中元素个数小于 B 中元素个数", "f 不是函数，因为 B 中有元素在 A 中没有原像"}, 'A'));
        questions.add(new Question("15. 具有 6 个顶点的无向完全图的边数为？",
                new String[]{"15", "20", "30", "45"}, 'A'));
        questions.add(new Question("16. 在无向图 G = <V, E> 中，顶点数 n = 4，边数 m = 6，则所有顶点的度数之和为？",
                new String[]{"6", "8", "10", "12"}, 'D'));
        questions.add(new Question("17. 设 G = <V, E> 是有向图，V = {v1, v2, v3}, E = {<v1, v2>, <v2, v3>, <v3, v1>}，则 G 是？",
                new String[]{"强连通图", "单向连通图", "弱连通图", "不连通图"}, 'A'));
        questions.add(new Question("18. 无向图 G 是欧拉图的充分必要条件是？",
                new String[]{"所有顶点的度数都是偶数", "图是连通的且所有顶点的度数都是奇数", "图中存在一条经过所有顶点的路径", "图是连通的且所有顶点的度数都是偶数"}, 'D'));
        questions.add(new Question("19. 一个有向图的邻接矩阵中第 i 行元素之和表示顶点 vi 的？",
                new String[]{"入度", "出度", "度数", "以上都不对"}, 'B'));
        questions.add(new Question("20. 设 T 是有 n 个顶点的无向树，则 T 的边数为？",
                new String[]{"n", "n - 1", "n + 1", "2n"}, 'B'));

        Collections.shuffle(questions);

        Scanner scanner = new Scanner(System.in);
        ArrayList<Question> wrongQuestions = new ArrayList<>();

        do {
            wrongQuestions.clear(); // 清空上一轮错误题目记录
            for (int i = 0; i < questions.size(); i++) {
                Question question = questions.get(i);
                question.display(i + 1);
                System.out.print("请输入答案（A/B/C/D）：");
                char answer = scanner.next().toUpperCase().charAt(0);

                if (answer != question.correctAnswer) {
                    System.out.println("答错了！正确答案是：" + question.correctAnswer + "\n");
                    wrongQuestions.add(question);
                } else {
                    System.out.println("答对了！\n");
                }
            }

            // 如果有错误题目，提示重做
            if (!wrongQuestions.isEmpty()) {
                System.out.println("以下题目答错了，将重新答题：");
                for (int i = 0; i < wrongQuestions.size(); i++) {
                    System.out.println("第 " + (i + 1) + " 题：" + wrongQuestions.get(i).question);
                }
                questions = new ArrayList<>(wrongQuestions); // 重置 questions 为错误题目列表
            }
        } while (!wrongQuestions.isEmpty()); // 继续循环，直到所有题目答对

        System.out.println("恭喜你，所有题目都答对了！");
        scanner.close();
    }
}

