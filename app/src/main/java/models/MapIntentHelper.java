package models;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;

public class MapIntentHelper {

    public static void openMap(Context context, String label, String address, String regionName, double lat, double lon) {
        // Если контекста нет — выходим, чтобы приложение не упало
        if (context == null) {
            return;
        }

        Uri uri;

        // Если есть реальные координаты — строим ссылку по ним
        if (lat != 0.0 || lon != 0.0) {
            String title = "Pin";

            if (label != null) {
                String trimmedLabel = label.trim();
                if (!trimmedLabel.isEmpty()) {
                    title = trimmedLabel;
                }
            }

            String encodedTitle = Uri.encode(title);
            uri = Uri.parse("geo:" + lat + "," + lon + "?q=" + lat + "," + lon + "(" + encodedTitle + ")");
        } else {
            // Если координат нет — склеиваем текстовый адрес из того, что есть
            String query = "";

            if (label != null) {
                String trimmedLabel = label.trim();
                if (!trimmedLabel.isEmpty()) {
                    query = trimmedLabel;
                }
            }

            if (address != null) {
                String trimmedAddress = address.trim();
                if (!trimmedAddress.isEmpty()) {
                    if (!query.isEmpty()) {
                        query = query + ", ";
                    }
                    query = query + trimmedAddress;
                }
            }

            if (regionName != null) {
                String trimmedRegion = regionName.trim();
                if (!trimmedRegion.isEmpty()) {
                    if (!query.isEmpty()) {
                        query = query + ", ";
                    }
                    query = query + trimmedRegion;
                }
            }

            // Если вообще ничего не заполнено — показываем сообщение и выходим
            if (query.isEmpty()) {
                Toast.makeText(context, "אין כתובת או מיקום", Toast.LENGTH_SHORT).show();
                return;
            }

            uri = Uri.parse("geo:0,0?q=" + Uri.encode(query));
        }

        // Создаём запрос на открытие карты и пробуем его запустить
        Intent intent = new Intent(Intent.ACTION_VIEW, uri);
        try {
            context.startActivity(intent);
        } catch (ActivityNotFoundException e) {
            Toast.makeText(context, "לא נמצאה אפליקציית מפות", Toast.LENGTH_SHORT).show();
        }
    }
}
