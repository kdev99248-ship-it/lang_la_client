package com.zenovux.langla;

import com.badlogic.gdx.Input;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3ApplicationConfiguration;
import com.zenovux.langla.handler.MyCrashHandler;
import com.zenovux.langla.listener.AppEventListener;
import com.zenovux.langla.listener.IDialogTextListener;
import com.zenovux.langla.listener.VoiceRecordPermissionCallback;
import com.zenovux.langla.model.Caption;

// Please note that on macOS your application needs to be started with the -XstartOnFirstThread JVM argument
public class DesktopLauncher implements AppEventListener, IDialogTextListener {

	private static DesktopLauncher launcher;
	private static Lwjgl3ApplicationConfiguration config;

	public static void main (String[] arg) {
		launcher = new DesktopLauncher();
		Thread.setDefaultUncaughtExceptionHandler(new MyCrashHandler(launcher));
		try {
			config = new Lwjgl3ApplicationConfiguration();
			GameM.a(launcher);
			config.setTitle("Dai Chien Lang La");
			config.setResizable(false);
			GameM.b(launcher);
			new Lwjgl3Application(GameM.l(), config);
			Caption.loadVN();
		} catch (Exception ex) {
			launcher.a("Thông Báo", "Rất tiếc! Máy tính của bạn cần hổ trợ tối thiểu phiên bản OpenGL 2.0 trở lên để chơi được Làng Lá - Hoá Giải Huyết Thù.");
		}
	}

	@Override
	public void a() {

	}

	@Override
	public void a(VoiceRecordPermissionCallback var1) {

	}

	@Override
	public boolean b() {
		return false;
	}

	@Override
	public void a(byte[] var1) {

	}

	@Override
	public byte[] b(byte[] var1) {
		return new byte[0];
	}

	@Override
	public boolean c() {
		return false;
	}

	@Override
	public void a(Input.TextInputListener var1, String var2, String var3, String var4) {

	}

	@Override
	public int a(String var1, String var2) {
		return 0;
	}
}
