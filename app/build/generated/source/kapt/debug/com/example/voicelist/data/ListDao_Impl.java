package com.example.voicelist.data;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@SuppressWarnings({"unchecked", "deprecation"})
public final class ListDao_Impl implements ListDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<ListEntity> __insertionAdapterOfListEntity;

  private final EntityDeletionOrUpdateAdapter<ListEntity> __deletionAdapterOfListEntity;

  private final EntityDeletionOrUpdateAdapter<ListEntity> __updateAdapterOfListEntity;

  public ListDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfListEntity = new EntityInsertionAdapter<ListEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `lists` (`id`,`name`,`iconRes`,`iconUri`,`createdAt`) VALUES (nullif(?, 0),?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ListEntity entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getName() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getName());
        }
        statement.bindLong(3, entity.getIconRes());
        if (entity.getIconUri() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getIconUri());
        }
        statement.bindLong(5, entity.getCreatedAt());
      }
    };
    this.__deletionAdapterOfListEntity = new EntityDeletionOrUpdateAdapter<ListEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `lists` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ListEntity entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfListEntity = new EntityDeletionOrUpdateAdapter<ListEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `lists` SET `id` = ?,`name` = ?,`iconRes` = ?,`iconUri` = ?,`createdAt` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ListEntity entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getName() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getName());
        }
        statement.bindLong(3, entity.getIconRes());
        if (entity.getIconUri() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getIconUri());
        }
        statement.bindLong(5, entity.getCreatedAt());
        statement.bindLong(6, entity.getId());
      }
    };
  }

  @Override
  public Object insertList(final ListEntity list, final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfListEntity.insertAndReturnId(list);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteList(final ListEntity list, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfListEntity.handle(list);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateList(final ListEntity list, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfListEntity.handle(list);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<ListSummary>> observeListSummaries() {
    final String _sql = "\n"
            + "        SELECT l.*, \n"
            + "        (SELECT COUNT(*) FROM items i WHERE i.listId = l.id AND i.checked = 0) AS pendingCount,\n"
            + "        (SELECT COUNT(*) FROM items i WHERE i.listId = l.id) AS totalCount\n"
            + "        FROM lists l\n"
            + "        ORDER BY l.createdAt DESC\n"
            + "    ";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"items",
        "lists"}, new Callable<List<ListSummary>>() {
      @Override
      @NonNull
      public List<ListSummary> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfIconRes = CursorUtil.getColumnIndexOrThrow(_cursor, "iconRes");
          final int _cursorIndexOfIconUri = CursorUtil.getColumnIndexOrThrow(_cursor, "iconUri");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfPendingCount = CursorUtil.getColumnIndexOrThrow(_cursor, "pendingCount");
          final int _cursorIndexOfTotalCount = CursorUtil.getColumnIndexOrThrow(_cursor, "totalCount");
          final List<ListSummary> _result = new ArrayList<ListSummary>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ListSummary _item;
            final int _tmpPendingCount;
            _tmpPendingCount = _cursor.getInt(_cursorIndexOfPendingCount);
            final int _tmpTotalCount;
            _tmpTotalCount = _cursor.getInt(_cursorIndexOfTotalCount);
            final ListEntity _tmpList;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpName;
            if (_cursor.isNull(_cursorIndexOfName)) {
              _tmpName = null;
            } else {
              _tmpName = _cursor.getString(_cursorIndexOfName);
            }
            final int _tmpIconRes;
            _tmpIconRes = _cursor.getInt(_cursorIndexOfIconRes);
            final String _tmpIconUri;
            if (_cursor.isNull(_cursorIndexOfIconUri)) {
              _tmpIconUri = null;
            } else {
              _tmpIconUri = _cursor.getString(_cursorIndexOfIconUri);
            }
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _tmpList = new ListEntity(_tmpId,_tmpName,_tmpIconRes,_tmpIconUri,_tmpCreatedAt);
            _item = new ListSummary(_tmpList,_tmpPendingCount,_tmpTotalCount);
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
  public Object getList(final long id, final Continuation<? super ListEntity> $completion) {
    final String _sql = "SELECT * FROM lists WHERE id = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<ListEntity>() {
      @Override
      @Nullable
      public ListEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfIconRes = CursorUtil.getColumnIndexOrThrow(_cursor, "iconRes");
          final int _cursorIndexOfIconUri = CursorUtil.getColumnIndexOrThrow(_cursor, "iconUri");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final ListEntity _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpName;
            if (_cursor.isNull(_cursorIndexOfName)) {
              _tmpName = null;
            } else {
              _tmpName = _cursor.getString(_cursorIndexOfName);
            }
            final int _tmpIconRes;
            _tmpIconRes = _cursor.getInt(_cursorIndexOfIconRes);
            final String _tmpIconUri;
            if (_cursor.isNull(_cursorIndexOfIconUri)) {
              _tmpIconUri = null;
            } else {
              _tmpIconUri = _cursor.getString(_cursorIndexOfIconUri);
            }
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _result = new ListEntity(_tmpId,_tmpName,_tmpIconRes,_tmpIconUri,_tmpCreatedAt);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
