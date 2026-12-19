package top.niunaijun.blackboxa.util

import android.content.Context
import android.content.Intent
import androidx.core.content.pm.ShortcutInfoCompat
import androidx.core.content.pm.ShortcutManagerCompat
import androidx.core.graphics.drawable.IconCompat
import com.afollestad.materialdialogs.MaterialDialog
import top.niunaijun.blackboxa.R
import top.niunaijun.blackboxa.app.App
import top.niunaijun.blackboxa.app.AppManager
import top.niunaijun.blackboxa.bean.AppInfo
import top.niunaijun.blackboxa.util.ContextUtil.openAppSystemSettings
import top.niunaijun.blackboxa.view.main.ShortcutActivity


object ShortcutUtil {


    
    /**
     * Pins a home-screen shortcut for a cloned app. The label is always the original app name
     * and the icon is the original icon plus a green badge with the instance number.
     */
    fun createShortcut(context: Context, userID: Int, info: AppInfo) {
        if (!ShortcutManagerCompat.isRequestPinShortcutSupported(context)) {
            toast(R.string.cannot_create_shortcut)
            return
        }

        val intent = Intent(context, ShortcutActivity::class.java)
            .setAction(Intent.ACTION_MAIN)
            .putExtra("pkg", info.packageName)
            .putExtra("userId", userID)

        val baseIcon = info.icon ?: context.packageManager.defaultActivityIcon
        val badged = BadgeIcon.create(baseIcon, userID + 1)

        val shortcutInfo: ShortcutInfoCompat =
            ShortcutInfoCompat.Builder(context, info.packageName + userID)
                .setIntent(intent)
                .setShortLabel(info.name)
                .setLongLabel(info.name)
                .setIcon(IconCompat.createWithBitmap(badged))
                .build()

        ShortcutManagerCompat.requestPinShortcut(context, shortcutInfo, null)
        showAllowPermissionDialog(context)
    }

    private fun showAllowPermissionDialog(context: Context){
        if (!AppManager.mBlackBoxLoader.showShortcutPermissionDialog()){
            return
        }

        MaterialDialog(context).show {
            title(R.string.try_add_shortcut)
            message(R.string.add_shortcut_fail_msg)
            positiveButton(R.string.done)
            negativeButton(R.string.permission_setting){
                App.getContext().openAppSystemSettings()
            }

            neutralButton(R.string.no_reminders){
                AppManager.mBlackBoxLoader.invalidShortcutPermissionDialog(false)
            }
        }

    }
}