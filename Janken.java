import java.io.BufferedReader;
import java.io.IOException;
import java.util.Random;

class Janken 
{
	
	public int play(BufferedReader br) throws IOException
	{
			Random random = new Random();
			int n1 = random.nextInt(3);
			
			System.out.println("◇最初はグー、じゃんけん...(数字を入力)");
			System.out.println("1：グー");
			System.out.println("2：チョキ");
			System.out.println("3：パー");
			
			String str = br.readLine();
			int num = Integer.parseInt(str);
						
			switch (num) {
			case 1:
				System.out.println("あなたの手：グー");
				break;
			case 2:
				System.out.println("あなたの手：チョキ");
				break;
			case 3:
				System.out.println("あなたの手：パー");
				break;
			}
			

			
			int cpu = n1 + 1;

			
			switch (cpu) {
			case 1:
				System.out.println("あいての手：グー");
				break;
			case 2:
				System.out.println("あいての手：チョキ");
				break;
			case 3:
				System.out.println("あいての手：パー");
				break;
			}
			
			System.out.println("");
			
			if (num == cpu){
				System.out.println("△同士討ち！お互いに5ダメージ！");
				return 0;
			} else if ((num == 1 && cpu == 2) ||
					   (num == 2 && cpu == 3) ||
					   (num == 3 && cpu == 1) ) {
				System.out.println("◎あなたの攻撃！あいてに20ダメージ！");
				return 1;
			} else {
				System.out.println("×あいての攻撃！あなたに20ダメージ！");
				return -1;
			}
	}
}
