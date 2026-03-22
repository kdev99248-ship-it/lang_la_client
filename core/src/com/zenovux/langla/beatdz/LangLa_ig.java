package com.zenovux.langla.beatdz;

import com.zenovux.langla.beatdz2.AppListener;
import com.zenovux.langla.beatdz2.DataCenter;
import com.zenovux.langla.beatdz2.MainScreen;
import com.zenovux.langla.beatdz2.Utlis;

public class LangLa_ig implements Runnable {

    public void run() {
        try {
            AppListener.d = Binary2.a("b", (MainScreen) null);
            AppListener.e = Binary2.a("c", (MainScreen) null);

            while (!DataCenter.at) {
                Utlis.sleep(500L);
            }

            AppListener.c();
            AppListener.g = true;
        } catch (Exception var2) {
            Utlis.println(var2);
        }
    }
}
