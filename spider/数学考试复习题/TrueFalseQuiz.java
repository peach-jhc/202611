package 数学考试复习题;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

class TrueFalseQuestion {
    String question;
    boolean correctAnswer; // true表示对，false表示错

    public TrueFalseQuestion(String question, boolean correctAnswer) {
        this.question = question;
        this.correctAnswer = correctAnswer;
    }

    public void display(int questionNumber) {
        System.out.println("第 " + questionNumber + " 题：");
        System.out.println(question + " （对/错）");
    }

    public boolean checkAnswer(String userInput) {
        return (userInput.equalsIgnoreCase("对") && correctAnswer) ||
                (userInput.equalsIgnoreCase("错") && !correctAnswer);
    }
}

public class TrueFalseQuiz {
    public static void main(String[] args) {
        ArrayList<TrueFalseQuestion> questions = new ArrayList<>();
        ArrayList<TrueFalseQuestion> wrongQuestions = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        // 添加题目
        questions.add(new TrueFalseQuestion("¬(∀x P(x)) 等价于 ∃x ¬P(x)，此说法", true));
        questions.add(new TrueFalseQuestion("对于任意谓词 P(x)，∀x P(x) 为真，则 ∃x P(x) 一定为真，此说法", true));
        questions.add(new TrueFalseQuestion("设个体域为整数集，P(x)：x 是偶数，则 ¬(∃x P(x)) 表示 “所有整数都不是偶数”，此说法", true));
        questions.add(new TrueFalseQuestion("∀x (P(x) ∧ Q(x)) 等价于 ∀x P(x) ∧ ∀x Q(x)，此说法", true));
        questions.add(new TrueFalseQuestion("对于任意集合 A, B，都有 (A ∪ B)ⁿ = Aⁿ ∩ Bⁿ。", true));
        questions.add(new TrueFalseQuestion("若 A × B = ∅，则 A = ∅ 或 B = ∅。", true));
        questions.add(new TrueFalseQuestion("如果集合 A = {a, b, c}，二元关系 R = {<a, a>, <b, b>, <c, c>, <a, b>} 是自反的。", true));
        questions.add(new TrueFalseQuestion("设 R 是从集合 A 到集合 B 的二元关系，I_A 和 I_B 分别是 A 和 B 上的恒等关系，那么 I_A ∘ R = R ∘ I_B = R。", true));
        questions.add(new TrueFalseQuestion("设 R 是集合 A 上的关系，如果 R 是对称且传递的，那么 R 一定是自反的。", true));
        questions.add(new TrueFalseQuestion("朋友关系是等价关系。", false));
        questions.add(new TrueFalseQuestion("设 A = {1, 2, 3}, B = {4, 5, 6}, f = {<1, 4>, <2, 5>, <3, 6>}，则 f 是从 A 到 B 的满射。", false));
        questions.add(new TrueFalseQuestion("设 A = {1, 2, 3, 4}, B = {5, 6, 7}, f = {<1, 5>, <2, 6>, <3, 6>, <4, 7>}，因为 B 中的元素 6 有两个原像 2 和 3，所以 f 不是映射。", false));
        questions.add(new TrueFalseQuestion("设 A = {1, 2, 3}, B = {4, 5, 6}, f = {<1, 4>, <2, 5>, <3, 6>}，则 f 既是从 A 到 B 的映射也是函数。", true));
        questions.add(new TrueFalseQuestion("任何无向图中，奇数度顶点的个数一定是偶数。", true));
        questions.add(new TrueFalseQuestion("如果一个无向图是连通图，那么它一定是强连通图。", false));
        questions.add(new TrueFalseQuestion("具有 n 个顶点的无向完全图 Kn 的边数为 n(n-1)。", false));
        questions.add(new TrueFalseQuestion("有向图的可达矩阵中，若元素 a[i][j] = 1，则表示从顶点 vi 到顶点 vj 存在路径。", true));
        questions.add(new TrueFalseQuestion("无向图的生成树是该无向图的子图。", true));
        questions.add(new TrueFalseQuestion("一个有向图是哈密顿图当且仅当它存在一条经过所有顶点恰好一次的回路。", true));
        Collections.shuffle(questions);
        // 主循环
        do {
            wrongQuestions.clear(); // 清空上一轮错误题目
            for (int i = 0; i < questions.size(); i++) {
                TrueFalseQuestion question = questions.get(i);
                question.display(i + 1);
                System.out.print("请输入答案（对/错）：");
                String answer = scanner.next();

                if (!question.checkAnswer(answer)) {
                    System.out.println("答错了！\n");
                    wrongQuestions.add(question);
                } else {
                    System.out.println("答对了！\n");
                }
            }

            if (!wrongQuestions.isEmpty()) {
                System.out.println("你答错了以下题目，接下来需要重新作答：");
                for (int i = 0; i < wrongQuestions.size(); i++) {
                    System.out.println("第 " + (i + 1) + " 题: " + wrongQuestions.get(i).question);
                }
            }
        } while (!wrongQuestions.isEmpty());

        System.out.println("恭喜你，所有题目全部答对！");
        scanner.close();
    }
}
