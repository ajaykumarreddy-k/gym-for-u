package com.gymforu.app.data.local;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.EntityUpsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.gymforu.app.data.model.StepEntry;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.StringBuilder;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class StepsDao_Impl implements StepsDao {
  private final RoomDatabase __db;

  private final EntityUpsertionAdapter<StepEntry> __upsertionAdapterOfStepEntry;

  public StepsDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__upsertionAdapterOfStepEntry = new EntityUpsertionAdapter<StepEntry>(new EntityInsertionAdapter<StepEntry>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT INTO `steps` (`date`,`steps`,`distanceKm`,`caloriesBurned`,`foodCalories`) VALUES (?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final StepEntry entity) {
        if (entity.getDate() == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.getDate());
        }
        statement.bindLong(2, entity.getSteps());
        statement.bindDouble(3, entity.getDistanceKm());
        statement.bindDouble(4, entity.getCaloriesBurned());
        statement.bindLong(5, entity.getFoodCalories());
      }
    }, new EntityDeletionOrUpdateAdapter<StepEntry>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE `steps` SET `date` = ?,`steps` = ?,`distanceKm` = ?,`caloriesBurned` = ?,`foodCalories` = ? WHERE `date` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final StepEntry entity) {
        if (entity.getDate() == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.getDate());
        }
        statement.bindLong(2, entity.getSteps());
        statement.bindDouble(3, entity.getDistanceKm());
        statement.bindDouble(4, entity.getCaloriesBurned());
        statement.bindLong(5, entity.getFoodCalories());
        if (entity.getDate() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getDate());
        }
      }
    });
  }

  @Override
  public Object upsert(final StepEntry entry, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __upsertionAdapterOfStepEntry.upsert(entry);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<StepEntry> getForDate(final String date) {
    final String _sql = "SELECT * FROM steps WHERE date = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (date == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, date);
    }
    return CoroutinesRoom.createFlow(__db, false, new String[] {"steps"}, new Callable<StepEntry>() {
      @Override
      @Nullable
      public StepEntry call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfDate = CursorUtil.getColumnIndexOrThrow(_cursor, "date");
          final int _cursorIndexOfSteps = CursorUtil.getColumnIndexOrThrow(_cursor, "steps");
          final int _cursorIndexOfDistanceKm = CursorUtil.getColumnIndexOrThrow(_cursor, "distanceKm");
          final int _cursorIndexOfCaloriesBurned = CursorUtil.getColumnIndexOrThrow(_cursor, "caloriesBurned");
          final int _cursorIndexOfFoodCalories = CursorUtil.getColumnIndexOrThrow(_cursor, "foodCalories");
          final StepEntry _result;
          if (_cursor.moveToFirst()) {
            final String _tmpDate;
            if (_cursor.isNull(_cursorIndexOfDate)) {
              _tmpDate = null;
            } else {
              _tmpDate = _cursor.getString(_cursorIndexOfDate);
            }
            final int _tmpSteps;
            _tmpSteps = _cursor.getInt(_cursorIndexOfSteps);
            final double _tmpDistanceKm;
            _tmpDistanceKm = _cursor.getDouble(_cursorIndexOfDistanceKm);
            final double _tmpCaloriesBurned;
            _tmpCaloriesBurned = _cursor.getDouble(_cursorIndexOfCaloriesBurned);
            final int _tmpFoodCalories;
            _tmpFoodCalories = _cursor.getInt(_cursorIndexOfFoodCalories);
            _result = new StepEntry(_tmpDate,_tmpSteps,_tmpDistanceKm,_tmpCaloriesBurned,_tmpFoodCalories);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<StepEntry>> getForDates(final List<String> dates) {
    final StringBuilder _stringBuilder = StringUtil.newStringBuilder();
    _stringBuilder.append("SELECT * FROM steps WHERE date IN (");
    final int _inputSize = dates.size();
    StringUtil.appendPlaceholders(_stringBuilder, _inputSize);
    _stringBuilder.append(")");
    final String _sql = _stringBuilder.toString();
    final int _argCount = 0 + _inputSize;
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, _argCount);
    int _argIndex = 1;
    for (String _item : dates) {
      if (_item == null) {
        _statement.bindNull(_argIndex);
      } else {
        _statement.bindString(_argIndex, _item);
      }
      _argIndex++;
    }
    return CoroutinesRoom.createFlow(__db, false, new String[] {"steps"}, new Callable<List<StepEntry>>() {
      @Override
      @NonNull
      public List<StepEntry> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfDate = CursorUtil.getColumnIndexOrThrow(_cursor, "date");
          final int _cursorIndexOfSteps = CursorUtil.getColumnIndexOrThrow(_cursor, "steps");
          final int _cursorIndexOfDistanceKm = CursorUtil.getColumnIndexOrThrow(_cursor, "distanceKm");
          final int _cursorIndexOfCaloriesBurned = CursorUtil.getColumnIndexOrThrow(_cursor, "caloriesBurned");
          final int _cursorIndexOfFoodCalories = CursorUtil.getColumnIndexOrThrow(_cursor, "foodCalories");
          final List<StepEntry> _result = new ArrayList<StepEntry>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final StepEntry _item_1;
            final String _tmpDate;
            if (_cursor.isNull(_cursorIndexOfDate)) {
              _tmpDate = null;
            } else {
              _tmpDate = _cursor.getString(_cursorIndexOfDate);
            }
            final int _tmpSteps;
            _tmpSteps = _cursor.getInt(_cursorIndexOfSteps);
            final double _tmpDistanceKm;
            _tmpDistanceKm = _cursor.getDouble(_cursorIndexOfDistanceKm);
            final double _tmpCaloriesBurned;
            _tmpCaloriesBurned = _cursor.getDouble(_cursorIndexOfCaloriesBurned);
            final int _tmpFoodCalories;
            _tmpFoodCalories = _cursor.getInt(_cursorIndexOfFoodCalories);
            _item_1 = new StepEntry(_tmpDate,_tmpSteps,_tmpDistanceKm,_tmpCaloriesBurned,_tmpFoodCalories);
            _result.add(_item_1);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<StepEntry>> getAllByDateDesc() {
    final String _sql = "SELECT * FROM steps ORDER BY date DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"steps"}, new Callable<List<StepEntry>>() {
      @Override
      @NonNull
      public List<StepEntry> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfDate = CursorUtil.getColumnIndexOrThrow(_cursor, "date");
          final int _cursorIndexOfSteps = CursorUtil.getColumnIndexOrThrow(_cursor, "steps");
          final int _cursorIndexOfDistanceKm = CursorUtil.getColumnIndexOrThrow(_cursor, "distanceKm");
          final int _cursorIndexOfCaloriesBurned = CursorUtil.getColumnIndexOrThrow(_cursor, "caloriesBurned");
          final int _cursorIndexOfFoodCalories = CursorUtil.getColumnIndexOrThrow(_cursor, "foodCalories");
          final List<StepEntry> _result = new ArrayList<StepEntry>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final StepEntry _item;
            final String _tmpDate;
            if (_cursor.isNull(_cursorIndexOfDate)) {
              _tmpDate = null;
            } else {
              _tmpDate = _cursor.getString(_cursorIndexOfDate);
            }
            final int _tmpSteps;
            _tmpSteps = _cursor.getInt(_cursorIndexOfSteps);
            final double _tmpDistanceKm;
            _tmpDistanceKm = _cursor.getDouble(_cursorIndexOfDistanceKm);
            final double _tmpCaloriesBurned;
            _tmpCaloriesBurned = _cursor.getDouble(_cursorIndexOfCaloriesBurned);
            final int _tmpFoodCalories;
            _tmpFoodCalories = _cursor.getInt(_cursorIndexOfFoodCalories);
            _item = new StepEntry(_tmpDate,_tmpSteps,_tmpDistanceKm,_tmpCaloriesBurned,_tmpFoodCalories);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<StepEntry>> getFromDate(final String from) {
    final String _sql = "SELECT * FROM steps WHERE date >= ? ORDER BY date ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (from == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, from);
    }
    return CoroutinesRoom.createFlow(__db, false, new String[] {"steps"}, new Callable<List<StepEntry>>() {
      @Override
      @NonNull
      public List<StepEntry> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfDate = CursorUtil.getColumnIndexOrThrow(_cursor, "date");
          final int _cursorIndexOfSteps = CursorUtil.getColumnIndexOrThrow(_cursor, "steps");
          final int _cursorIndexOfDistanceKm = CursorUtil.getColumnIndexOrThrow(_cursor, "distanceKm");
          final int _cursorIndexOfCaloriesBurned = CursorUtil.getColumnIndexOrThrow(_cursor, "caloriesBurned");
          final int _cursorIndexOfFoodCalories = CursorUtil.getColumnIndexOrThrow(_cursor, "foodCalories");
          final List<StepEntry> _result = new ArrayList<StepEntry>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final StepEntry _item;
            final String _tmpDate;
            if (_cursor.isNull(_cursorIndexOfDate)) {
              _tmpDate = null;
            } else {
              _tmpDate = _cursor.getString(_cursorIndexOfDate);
            }
            final int _tmpSteps;
            _tmpSteps = _cursor.getInt(_cursorIndexOfSteps);
            final double _tmpDistanceKm;
            _tmpDistanceKm = _cursor.getDouble(_cursorIndexOfDistanceKm);
            final double _tmpCaloriesBurned;
            _tmpCaloriesBurned = _cursor.getDouble(_cursorIndexOfCaloriesBurned);
            final int _tmpFoodCalories;
            _tmpFoodCalories = _cursor.getInt(_cursorIndexOfFoodCalories);
            _item = new StepEntry(_tmpDate,_tmpSteps,_tmpDistanceKm,_tmpCaloriesBurned,_tmpFoodCalories);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
