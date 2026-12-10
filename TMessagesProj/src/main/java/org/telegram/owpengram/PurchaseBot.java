package org.telegram.owpengram;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;

import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.LaunchActivity;

public final class PurchaseBot {
    public static final String USERNAME = "HypirGramBot";
    public static final boolean ENABLED = true;

    // Пакеты настоящего Telegram: основной, версия с сайта, бета.
    private static final String[] TELEGRAM_PACKAGES = {
            "org.telegram.messenger",
            "org.telegram.messenger.web",
            "org.telegram.messenger.beta"
    };

    private PurchaseBot() {}

    /** Открывает бота покупок в настоящем Telegram. Возвращает true, если запрос обработан. */
    public static boolean open(BaseFragment fragment) {
        Context context = fragment != null && fragment.getParentActivity() != null
                ? fragment.getParentActivity()
                : LaunchActivity.instance;
        if (context == null) {
            return false;
        }
        Uri uri = Uri.parse("tg://resolve?domain=" + USERNAME);
        for (String pkg : TELEGRAM_PACKAGES) {
            try {
                Intent intent = new Intent(Intent.ACTION_VIEW, uri);
                intent.setPackage(pkg);
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                context.startActivity(intent);
                return true;
            } catch (ActivityNotFoundException ignored) {
                // этого пакета нет, пробуем следующий
            }
        }
        Toast.makeText(context, "Установите Telegram, чтобы перейти к боту @" + USERNAME, Toast.LENGTH_LONG).show();
        return true;
    }
}