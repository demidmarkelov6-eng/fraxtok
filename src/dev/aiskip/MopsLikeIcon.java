package dev.aiskip;

import android.content.Context;
import android.graphics.*;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.BitmapDrawable;

public class MopsLikeIcon {
    // Обводка (не лайкнуто)
    public static Drawable getOutline(Context ctx, int sizePx) {
        return makeBitmap(ctx, sizePx, false);
    }
    
    // Заливка (лайкнуто)
    public static Drawable getFilled(Context ctx, int sizePx) {
        return makeBitmap(ctx, sizePx, true);
    }

    private static Drawable makeBitmap(Context ctx, int sizePx, boolean filled) {
        Bitmap bmp = Bitmap.createBitmap(sizePx, sizePx, Bitmap.Config.ARGB_8888);
        Canvas c = new Canvas(bmp);
        
        // Масштабируем координаты (в SVG было 200x200)
        float scale = sizePx / 200f;
        c.scale(scale, scale);
        
        Paint p = new Paint(Paint.ANTI_ALIAS_FLAG);
        p.setStyle(filled ? Paint.Style.FILL : Paint.Style.STROKE);
        p.setStrokeWidth(6);
        
        // Цвета
        int colOutline = 0xFF000000; // чёрный
        int colFur = 0xFFF5F5F5;     // светлый бежевый (можешь поменять)
        int colEar = 0xFF2b2b2b;
        int colEye = 0xFF111111;
        int colMuzzle = 0xFFE0E0E0;
        
        // Уши
        p.setColor(filled ? colEar : colOutline);
        c.drawOval(33, 38, 77, 102, p);
        c.drawOval(123, 38, 167, 102, p);
        
        // Голова
        p.setColor(filled ? colFur : colOutline);
        c.drawOval(38, 54, 162, 166, p);
        
        // Складки на лбу
        p.setColor(filled ? 0xFFBDBDBD : colOutline);
        c.drawPath(curve(65,85,100,70,135,85), p);
        c.drawPath(curve(70,100,100,88,130,100), p);
        
        // Глаза
        p.setColor(filled ? colEye : colOutline);
        c.drawCircle(78, 112, 11, p);
        c.drawCircle(122, 112, 11, p);
        // блики (только если залит)
        if (filled) {
            p.setColor(0xFFFFFFFF);
            c.drawCircle(81, 109, 3, p);
            c.drawCircle(125, 109, 3, p);
        }
        
        // Морда
        p.setColor(filled ? colMuzzle : colOutline);
        c.drawOval(66, 114, 134, 162, p);
        
        // Нос
        p.setColor(filled ? colEye : colOutline);
        c.drawOval(90, 123, 110, 137, p);
        
        // Рот
        p.setColor(colOutline);
        c.drawPath(blow(100,137,86,148,78,142), p);
        c.drawPath(blow(100,137,114,148,122,142), p);
        
        // Брыли (складки по бокам)
        p.setColor(filled ? 0xFFBDBDBD : colOutline);
        c.drawPath(blow(72,132,66,144,76,152), p);
        c.drawPath(blow(128,132,134,144,124,152), p);
        
        return new BitmapDrawable(ctx.getResources(), bmp);
    }

    // Вспомогательные методы для кривых (приблизительно)
    private static Path curve(float x1, float y1, float cx, float cy, float x2, float y2) {
        Path path = new Path();
        path.moveTo(x1, y1);
        path.quadTo(cx, cy, x2, y2);
        return path;
    }

    private static Path blow(float x1, float y1, float cx, float cy, float x2, float y2) {
        Path path = new Path();
        path.moveTo(x1, y1);
        path.quadTo(cx, cy, x2, y2);
        return path;
    }
}
