package com.example.inventoryappmultimod.core.database.local.dao

import androidx.room.EntityDeleteOrUpdateAdapter
import androidx.room.EntityInsertAdapter
import androidx.room.RoomDatabase
import androidx.room.coroutines.createFlow
import androidx.room.util.getColumnIndexOrThrow
import androidx.room.util.performSuspending
import androidx.sqlite.SQLiteStatement
import com.example.inventoryappmultimod.core.database.local.entity.SyncQueueEntity
import javax.`annotation`.processing.Generated
import kotlin.Int
import kotlin.Long
import kotlin.String
import kotlin.Suppress
import kotlin.Unit
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlin.collections.mutableListOf
import kotlin.reflect.KClass
import kotlinx.coroutines.flow.Flow

@Generated(value = ["androidx.room.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION", "REMOVAL"])
public class SyncQueueDao_Impl(
  __db: RoomDatabase,
) : SyncQueueDao {
  private val __db: RoomDatabase

  private val __insertAdapterOfSyncQueueEntity: EntityInsertAdapter<SyncQueueEntity>

  private val __deleteAdapterOfSyncQueueEntity: EntityDeleteOrUpdateAdapter<SyncQueueEntity>
  init {
    this.__db = __db
    this.__insertAdapterOfSyncQueueEntity = object : EntityInsertAdapter<SyncQueueEntity>() {
      protected override fun createQuery(): String =
          "INSERT OR ABORT INTO `sync_queue` (`id`,`tableName`,`recordId`,`operation`,`payload`,`createdAt`) VALUES (nullif(?, 0),?,?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: SyncQueueEntity) {
        statement.bindLong(1, entity.id)
        statement.bindText(2, entity.tableName)
        statement.bindText(3, entity.recordId)
        statement.bindText(4, entity.operation)
        statement.bindText(5, entity.payload)
        statement.bindLong(6, entity.createdAt)
      }
    }
    this.__deleteAdapterOfSyncQueueEntity = object : EntityDeleteOrUpdateAdapter<SyncQueueEntity>()
        {
      protected override fun createQuery(): String = "DELETE FROM `sync_queue` WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: SyncQueueEntity) {
        statement.bindLong(1, entity.id)
      }
    }
  }

  public override suspend fun insert(item: SyncQueueEntity): Unit = performSuspending(__db, false,
      true) { _connection ->
    __insertAdapterOfSyncQueueEntity.insert(_connection, item)
  }

  public override suspend fun delete(item: SyncQueueEntity): Unit = performSuspending(__db, false,
      true) { _connection ->
    __deleteAdapterOfSyncQueueEntity.handle(_connection, item)
  }

  public override fun getAll(): Flow<List<SyncQueueEntity>> {
    val _sql: String = "SELECT * FROM sync_queue ORDER BY createdAt ASC"
    return createFlow(__db, false, arrayOf("sync_queue")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfTableName: Int = getColumnIndexOrThrow(_stmt, "tableName")
        val _columnIndexOfRecordId: Int = getColumnIndexOrThrow(_stmt, "recordId")
        val _columnIndexOfOperation: Int = getColumnIndexOrThrow(_stmt, "operation")
        val _columnIndexOfPayload: Int = getColumnIndexOrThrow(_stmt, "payload")
        val _columnIndexOfCreatedAt: Int = getColumnIndexOrThrow(_stmt, "createdAt")
        val _result: MutableList<SyncQueueEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item: SyncQueueEntity
          val _tmpId: Long
          _tmpId = _stmt.getLong(_columnIndexOfId)
          val _tmpTableName: String
          _tmpTableName = _stmt.getText(_columnIndexOfTableName)
          val _tmpRecordId: String
          _tmpRecordId = _stmt.getText(_columnIndexOfRecordId)
          val _tmpOperation: String
          _tmpOperation = _stmt.getText(_columnIndexOfOperation)
          val _tmpPayload: String
          _tmpPayload = _stmt.getText(_columnIndexOfPayload)
          val _tmpCreatedAt: Long
          _tmpCreatedAt = _stmt.getLong(_columnIndexOfCreatedAt)
          _item =
              SyncQueueEntity(_tmpId,_tmpTableName,_tmpRecordId,_tmpOperation,_tmpPayload,_tmpCreatedAt)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun deleteById(id: Long) {
    val _sql: String = "DELETE FROM sync_queue WHERE id = ?"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindLong(_argIndex, id)
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun clearAll() {
    val _sql: String = "DELETE FROM sync_queue"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public companion object {
    public fun getRequiredConverters(): List<KClass<*>> = emptyList()
  }
}
