
import java.awt.Color;  // bgColor = Color.black の実行に必要

public class Star {

    int x, y;      // 三角形の中心座標
    int nPoints ;  // 三角形の頂点数
    double[] xPoints; // 三角形の頂点 x 座標を格納する配列
    double[] yPoints; // 三角形の頂点 y 座標を格納する配列
    int vx, vy;    // 三角形の中心座標の変化量
    int size;      // 三角形の大きさ

    /** コンストラクタ */
    public Star(int x, int y, int vx, int vy, int size) {

        this.x = x;
        this.y = y;

        this.vx = vx;
        this.vy = vy;

        this.size = size;

        nPoints = 5;     // 星なので頂点数に 3 を代入している

        xPoints = new double[nPoints]; // double 型の配列(要素数 nPoints)を作成
        yPoints = new double[nPoints]; // double 型の配列(要素数 nPoints)を作成

        setPoints();  // 頂点の座標を更新
    }

    /** 中心座標(x, y) を持つ三角形の頂点座標を設定する */
    public void setPoints() {
    	
    	double cos18=Math.cos(Math.toRadians(18));
		double tan18=Math.tan(Math.toRadians(18));
    	
		double cos90=Math.cos(Math.toRadians(90));
		double tan90=Math.tan(Math.toRadians(90));
		
		double cos162=Math.cos(Math.toRadians(162));
		double tan162=Math.tan(Math.toRadians(162));
		
		double cos234=Math.cos(Math.toRadians(234));
		double tan234=Math.tan(Math.toRadians(234));
		
		double cos306=Math.cos(Math.toRadians(306));
		double tan306=Math.tan(Math.toRadians(306));

		/*// 頂点 0 の座標
		xPoints[0] = x ;
		yPoints[0] = y - size;
		*/
		/*
		// 頂点 0 の座標
		xPoints[0] = x + (int)(cos90*size);
		yPoints[0] = y - (int)(tan90*cos90*size);
		
        // 頂点 1 の座標
        xPoints[1] = x + (int)(cos306*size);
        yPoints[1] = y - (int)(tan306*cos306*size);
        
        // 頂点 2 の座標
        xPoints[2] = x + (int)(cos162*size);
        yPoints[2] = y - (int)(tan162*cos162*size);
        
        // 頂点 3 の座標
        xPoints[3] = x + (int)(cos18*size);
        yPoints[3] = y - (int)(tan18*cos18*size);
        
        // 頂点 4 の座標
        xPoints[4] = x + (int)(cos234*size);
        yPoints[4] = y - (int)(tan234*cos234*size);
        */
		
		// 頂点 0 の座標
		xPoints[0] = x - (int)(cos90*size);
		yPoints[0] = y - (int)(tan90*cos90*size);
		
        // 頂点 1 の座標
        xPoints[1] = x - (int)(cos306*size);
        yPoints[1] = y - (int)(tan306*cos306*size);
        
        // 頂点 2 の座標
        xPoints[2] = x - (int)(cos162*size);
        yPoints[2] = y - (int)(tan162*cos162*size);
        
        // 頂点 3 の座標
        xPoints[3] = x - (int)(cos18*size);
        yPoints[3] = y - (int)(tan18*cos18*size);
        
        // 頂点 4 の座標
        xPoints[4] = x - (int)(cos234*size);
        yPoints[4] = y - (int)(tan234*cos234*size);

    }

    /** 頂点座標の配列 xPoints および yPoints を用いて三角形を描画 */
    public void draw(MyFrame2 frame) {
    	
    	int loc_x=x-size;
    	int loc_y=y-size;

        // TODO: (その 1.1) 以下の手順で線を引く for 文を書く
        //   頂点 0 から頂点 1 に drawLine で線を引く
        //   頂点 1 から頂点 2 に drawLine で線を引く
        //      :
        //   頂点 nPoints-2 から頂点 nPoints-1 に drawLine で線を引く
		for(int i=0; i<nPoints-1; i++) {

			/*各辺の確認用
			if(i==0) {
				frame.setColor(0, 255, 0);
			}
			else if(i==1) {
				frame.setColor(255, 0, 0);
			}
			else if(i==2) {
				frame.setColor(255, 255, 0);
			}
			else if(i==3) {
				frame.setColor(255, 255, 255);
			}
			*/
			
			frame.drawLine(xPoints[i] ,yPoints[i] ,xPoints[i+1] ,yPoints[i+1]);
    		
    	}
    	
		
        // TODO: (その 1.2) 頂点 nPoints-1 から頂点 0 に drawLine で線を引く
		//frame.setColor(0, 0, 255);
		frame.drawLine(xPoints[nPoints-1] ,yPoints[nPoints-1] ,xPoints[0] ,yPoints[0]);
		
		//frame.setColor(255, 0, 0);
		frame.drawLine(loc_x-size/2, loc_y-size, loc_x-2*size-size/2, loc_y-2*size-size);
		//frame.setColor(0, 255, 0);
		frame.drawLine(loc_x, loc_y, loc_x-2*size, loc_y-2*size);
		//frame.setColor(0, 0, 255);
		frame.drawLine(loc_x+size/2, loc_y+size, loc_x-2*size+size/2, loc_y-2*size+size);
    }

    /** 中心座標(x, y) を (vx, vy) だけ変化させる */
    public void move() {
        x += vx;
        y += vy;

        setPoints(); // 頂点の座標を再設定

        // TODO: (その 2) 三角形の移動を加速させる(変化量 (vx, vy) をそれぞれ 1 ずつ増やす)
        vx++;
        vy++;

    }

    /** テスト用の main メソッド(一つの三角形が流れ落ちていく) */
    public static void main(String[] args) {

        int ww = 400, wh = 400;     // ウィンドウの幅と高さ
        MyFrame2 f = new MyFrame2();
        f.bgColor = Color.black;    //背景色を黒に変更

        int x = 50, y = 50;
        int vx = 0, vy = 0;
        int size = 20;

        Star s = new Star(x, y, vx, vy, size);  // Triangle クラスのオブジェクト作成

        int animeT = 20;
        double wtime = 0.1;

        for(int t = 0; t < animeT; t++) {
            f.clear();

            // 三角形を黄色で描画
            f.setColor(255,255, 0);  
            s.draw(f);

            // 正しい中心座標 (x, y) を通る赤い十字を描画(軌道確認用)
            f.setColor(255, 0, 0);
            f.drawLine(x, 0, x, wh);
            f.drawLine(0, y, ww, y);

            /*
            // 三角形の中心座標を通る緑の十字を描画(レイアウト確認用)
            f.setColor(0, 255, 0);
            f.drawLine(s.x, 0, s.x, wh);
            f.drawLine(0, s.y, ww, s.y);
            */

            x += vx; y += vy;
            vx += 1; vy += 1;

            // 三角形の移動
            s.move();
            f.sleep(wtime);
        }
    }
}