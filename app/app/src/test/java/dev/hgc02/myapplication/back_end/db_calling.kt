package dev.hgc02.myapplication.back_end

// to do :make the data basic call (r&w)

import android.database.sqlite.SQLiteDatabase
import androidx.compose.runtime.Composable
import java.io.File

@Composable
fun send_to_Db(src: File, cacheDir: File, sql: String) =
    src.copyTo(File(cacheDir, src.name), overwrite = true).let { dbFile ->
        SQLiteDatabase.openDatabase(dbFile.path, null, SQLiteDatabase.OPEN_READONLY).use { db ->
            db.rawQuery(sql, null).use { c ->
                generateSequence { if (c.moveToNext()) (0 until c.columnCount).map(c::getString) else null }.toList()
            }
        }
    }

