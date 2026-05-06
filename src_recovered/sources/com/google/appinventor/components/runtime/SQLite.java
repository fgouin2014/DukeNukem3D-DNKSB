package com.google.appinventor.components.runtime;

import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.PropertyCategory;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.runtime.util.YailList;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@DesignerComponent(category = ComponentCategory.ADVANCED, description = "This component can be used to manage your private database.", iconName = "images/sqlite.png", nonVisible = true, version = 1)
@SimpleObject
public class SQLite extends AndroidNonvisibleComponent implements Component {
    private String DB_NAME;
    private int DB_VERSION;
    String TAG;
    private Context context;
    private int rowsAffected;
    private SQLiteDatabase sqLiteDatabase;

    public SQLite(ComponentContainer container) {
        super(container.$form());
        this.TAG = "SQLite";
        this.DB_NAME = "SQLite.sdb";
        this.DB_VERSION = 1;
        this.rowsAffected = 0;
        this.context = container.$context();
        new MyDb(this.context);
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Returns the number of rows affected")
    public int RowsAffected() {
        return this.rowsAffected;
    }

    @SimpleFunction(description = "Used to run any valid SQLite query", userVisible = true)
    public YailList RunQuery(String query) {
        MyDb myDb = new MyDb(this.context);
        String query2 = query.trim();
        if (query2.toLowerCase().startsWith("select") || query2.toLowerCase().startsWith("explain")) {
            YailList result = myDb.selectQuery(query2);
            return result;
        }
        YailList result2 = myDb.execSql(query2);
        return result2;
    }

    @SimpleFunction(description = "Used to drop / delete table from database. Please note that this event will DELETE any data you may have on the table and will then delete table from the database. After this operation is completed, it can not be undone!", userVisible = true)
    public YailList DropTable(String tableName) {
        new MyDb(this.context);
        String query = "drop table if exists " + tableName;
        return RunQuery(query);
    }

    @SimpleFunction(description = "Used to retrieve list of existing tables from the database", userVisible = true)
    public YailList DisplayTables() {
        MyDb myDb = new MyDb(this.context);
        YailList result = myDb.selectQuery("SELECT tbl_name FROM sqlite_master WHERE type='table' and tbl_name != 'android_metadata'");
        return result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void determineRowsAffected(SQLiteDatabase db) {
        this.rowsAffected = 0;
        Cursor cursor = db.rawQuery("select total_changes()", null);
        if (cursor != null) {
            if (cursor.moveToFirst()) {
                this.rowsAffected = Integer.parseInt(cursor.getString(0));
            }
            cursor.close();
        }
    }

    public static String toCsvRow(String[] row) {
        StringBuilder csvRow = new StringBuilder();
        for (String anItem : row) {
            csvRow.append(anItem).append(",");
        }
        String result = csvRow.toString();
        if (result.endsWith(",")) {
            return result.substring(0, result.length() - 1);
        }
        return result;
    }

    private class MyDb extends SQLiteOpenHelper {
        public MyDb(Context context) {
            super(context, SQLite.this.DB_NAME, (SQLiteDatabase.CursorFactory) null, SQLite.this.DB_VERSION);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase database) {
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i2) {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public YailList selectQuery(String query) {
            List<String> records = new ArrayList<>();
            SQLiteDatabase db = getReadableDatabase();
            try {
                Cursor cursor = db.rawQuery(query, null);
                if (cursor != null) {
                    if (cursor.moveToFirst()) {
                        String[] columnNames = cursor.getColumnNames();
                        records.add(SQLite.toCsvRow(columnNames));
                        do {
                            StringBuilder sbRow = new StringBuilder("");
                            for (int i = 0; i < cursor.getColumnCount(); i++) {
                                sbRow.append(cursor.getString(i)).append(",");
                            }
                            String row = sbRow.toString();
                            if (row.endsWith(",")) {
                                row = row.substring(0, row.length() - 1);
                            }
                            records.add(row);
                        } while (cursor.moveToNext());
                    }
                    cursor.close();
                }
                SQLite.this.determineRowsAffected(db);
            } catch (Exception e) {
                Log.e("-----------", "Error was: " + e.getMessage());
            }
            db.close();
            SQLiteDatabase.releaseMemory();
            return YailList.makeList((List) records);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public YailList execSql(String sql) {
            List<String> result = new ArrayList<>();
            try {
                SQLiteDatabase db = getWritableDatabase();
                db.execSQL(sql);
                SQLite.this.determineRowsAffected(db);
                db.close();
                result.add("true");
            } catch (SQLException e) {
                Log.e(SQLite.this.TAG, "Error executing query. Error is: " + e.getMessage());
                result.add("false");
            }
            return YailList.makeList((List) result);
        }
    }
}
