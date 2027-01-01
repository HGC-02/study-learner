package dev.hgc02.myapplication.back_end

import  dev.hgc02.myapplication.back_end.RunAiOnce
import dev.hgc02.myapplication.back_end.send_to_Db

fun run_mc(user_input: String,db_dir: Any = "N/A"){
    var db_contrx: String = "N/A";
    if (db != "N/A"){
        send_to_Db()
    }
}