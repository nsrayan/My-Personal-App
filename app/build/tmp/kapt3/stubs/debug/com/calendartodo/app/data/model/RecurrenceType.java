package com.calendartodo.app.data.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.TypeConverters;
import com.calendartodo.app.data.db.Converters;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007\u00a8\u0006\b"}, d2 = {"Lcom/calendartodo/app/data/model/RecurrenceType;", "", "(Ljava/lang/String;I)V", "NONE", "DAILY", "WEEKLY", "MONTHLY", "CUSTOM", "app_debug"})
public enum RecurrenceType {
    /*public static final*/ NONE /* = new NONE() */,
    /*public static final*/ DAILY /* = new DAILY() */,
    /*public static final*/ WEEKLY /* = new WEEKLY() */,
    /*public static final*/ MONTHLY /* = new MONTHLY() */,
    /*public static final*/ CUSTOM /* = new CUSTOM() */;
    
    RecurrenceType() {
    }
    
    @org.jetbrains.annotations.NotNull()
    public static kotlin.enums.EnumEntries<com.calendartodo.app.data.model.RecurrenceType> getEntries() {
        return null;
    }
}