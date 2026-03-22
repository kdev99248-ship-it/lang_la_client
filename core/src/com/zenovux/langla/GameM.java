package com.zenovux.langla;

import com.zenovux.langla.beatdz.LangLa_dd;

import com.zenovux.langla.beatdz2.AppListener;
import com.zenovux.langla.beatdz2.GameSrc;
import com.zenovux.langla.listener.AppEventListener;
import com.zenovux.langla.listener.IDialogTextListener;

public class GameM extends AppListener {
   public static AppListener l() {
      return AppListener.gI();
   }

   public static void b(AppEventListener var0) {
      AppListener.gI().setAppEventListener(var0);
   }

   public static void a(IDialogTextListener var0) {
      LangLa_dd.a = var0;
   }

   public static void m() {
      GameSrc.gI();
   }
}
