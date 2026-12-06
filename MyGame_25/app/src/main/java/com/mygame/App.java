package com.mygame;

import java.io.*;
import com.jme3.system.*;
import iboxdb.localserver.*;

public class App {

    public static final AutoBox auto = config();

    public static IBox cube() {
        return auto.cube();
    }

    private static AutoBox config() {

        File dir = JmeSystem.getStorageFolder(JmeSystem.StorageFolderType.Internal);

        System.out.println(App.class.getName());
        dir = new File(dir, App.class.getName());
        dir = new File(dir, "Database");

        System.out.println("Database Path : " + dir.getAbsolutePath());
        DB.root(dir.getAbsolutePath());

        DB db = new DB();
        db.getConfig().ensureTable(new Ason(Id, 0L), "Table");

        return db.open();

    }

    public static void destroy() {
        auto.getDatabase().close();
    }

    public static final String Id = "Id";
    public static final String Count = "Count";

}
