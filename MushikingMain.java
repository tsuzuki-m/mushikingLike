import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

class Mushiking extends Janken {

	public static void main(String[] args) throws IOException
	{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		Mushiking game = new Mushiking();
		
		System.out.println("名前を入力してください。");
		String name = br.readLine();
		System.out.println("ようこそ、"+ name + "さん");
		
		while (true) { // ← 再戦ループ
			
			int myHP = 100; // ループの中に置くので、再戦のたびにリセットされる
			int cpuHP = 100;
			
			System.out.println("じゃんけんに勝つと相手にダメージ！");
			System.out.println("あいてのHPを0にすれば勝利です！");
			System.out.println("");
			System.out.println("【 " + name +"のHP" + myHP + " 】【 あいてのHP" + cpuHP + " 】");
			
			while (myHP > 0 && cpuHP > 0) {
				
				System.out.println("");
				
				int result = game.play(br);
				
				if (result == 1) {
				cpuHP -= 20;
				} else if (result == 0) {
				myHP -= 5;
				cpuHP -= 5;
				} else {
				myHP -= 20;
				}
				
				System.out.println("【 " + name +"のHP" + myHP + " 】【 あいてのHP" + cpuHP + " 】");
				System.out.println("");
				System.out.println("******************************************");
				}
				
				// 結果表示（引き分けを追加）
				if (myHP <= 0 && cpuHP <= 0) {
				System.out.println("お互い死にました…");
				} else if (cpuHP <= 0) {
				System.out.println(name + "の勝利！！！！！");
				} else {
				System.out.println(name + "は死にました…");
				}
				
				// 再戦の確認
				System.out.println("");
				System.out.println("再戦しますか？（1：再戦する／0：終了）");
				String str = br.readLine();
				int retry = Integer.parseInt(str);
				if (retry == 0) {
				break; // 外側のループを抜けて終了
				}
			}
		}
	}