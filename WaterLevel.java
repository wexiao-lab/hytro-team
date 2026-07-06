import java.util.ArrayList;
import java.util.Scanner;

public class WaterLevel {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Double> levels = new ArrayList<>();
        final double WARNING_LINE = 25.0;

        System.out.println("请输入水位观测值：");

        while(input.hasNextDouble()){
            double level = input.nextDouble();
            levels.add(level);
        }

        if (levels.isEmpty()){
            System.out.println("没有输入数据");
            return;
        }

        double sum = 0.0;
        double maxLevel = levels.get(0);
        double minLevel = levels.get(0);
        for (double v : levels){
            sum += v;
            maxLevel = Math.max(maxLevel, v);
            minLevel = Math.min(minLevel, v);
        }
        double average = sum / levels.size();

        if (maxLevel > WARNING_LINE){
            System.out.println("最高水位为" + maxLevel + "，超过警戒线25.0");
        }else{
            System.out.println("最高水位为" + maxLevel + "，未超过警戒线25.0");
        }
    }
}
