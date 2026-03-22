package com.zenovux.langla;

import android.os.Bundle;

import com.badlogic.gdx.Input;
import com.badlogic.gdx.backends.android.AndroidApplication;
import com.badlogic.gdx.backends.android.AndroidApplicationConfiguration;
import com.zenovux.langla.beatdz2.AppListener;
import com.zenovux.langla.listener.AppEventListener;
import com.zenovux.langla.listener.IDialogTextListener;
import com.zenovux.langla.listener.VoiceRecordPermissionCallback;
import com.zenovux.langla.model.Caption;

public class AndroidLauncher extends AndroidApplication implements AppEventListener, IDialogTextListener {

	@Override
	protected void onCreate (Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		AndroidApplicationConfiguration config = new AndroidApplicationConfiguration();
		GameM.a(this);
		initialize(GameM.l(), config);
		GameM.b(this);
		Caption.loadVN();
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
