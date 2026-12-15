package com.example.webdesignguide

import android.content.Context
import android.content.ContentValues
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class ArticleRepository(context: Context) : SQLiteOpenHelper(context, "design.db", null, 1) {
    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL("CREATE TABLE articles (id INTEGER PRIMARY KEY, title TEXT NOT NULL, category TEXT NOT NULL, body TEXT NOT NULL, favorite INTEGER NOT NULL DEFAULT 0)")
        val articles = listOf(
            Article(1, "Типографіка", "UI", "Використовуйте читабельні шрифти, достатній міжрядковий інтервал та чітку ієрархію заголовків. Обмежуйте кількість гарнітур."),
            Article(2, "Колірна палітра", "UI", "Виберіть основний, нейтральний та акцентний кольори. Перевіряйте контраст тексту і фону."),
            Article(3, "Композиція та сітка", "UI", "Сітка допомагає вирівнювати елементи. Повторювані відступи створюють ритм, а вільний простір виділяє головне."),
            Article(4, "Адаптивний дизайн", "UX", "Починайте з вузького екрана. Використовуйте гнучкі розміри, контрольні точки та перевіряйте різні ширини."),
            Article(5, "Зручність навігації", "UX", "Назви пунктів меню мають бути зрозумілими. Забезпечте передбачувані переходи та видимий зворотний зв’язок."),
            Article(6, "Доступність", "UX", "Не передавайте значення лише кольором. Додавайте альтернативний текст, підтримуйте клавіатуру та перевіряйте контраст."),
            Article(7, "Візуальна ієрархія", "UI", "Розмір, контраст і розташування допомагають визначити пріоритет елементів. Виділяйте основну дію."),
            Article(8, "Прототипування", "UX", "Створіть простий прототип, перевірте сценарії користувача та внесіть зміни до реалізації.")
        )
        articles.forEach { a ->
            db.insertOrThrow("articles", null, ContentValues().apply {
                put("id", a.id); put("title", a.title); put("category", a.category); put("body", a.body)
            })
        }
    }
    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) = Unit
    fun getAll(): List<Article> = readableDatabase.rawQuery("SELECT id,title,category,body,favorite FROM articles ORDER BY id", null).use { c ->
        buildList { while (c.moveToNext()) add(Article(c.getInt(0), c.getString(1), c.getString(2), c.getString(3), c.getInt(4) == 1)) }
    }
    fun toggle(id: Int) { writableDatabase.execSQL("UPDATE articles SET favorite = 1 - favorite WHERE id = ?", arrayOf(id)) }
}
