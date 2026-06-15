package com.example.inventoryappmultimod.core.database.local.dao

import androidx.room.EntityDeleteOrUpdateAdapter
import androidx.room.EntityInsertAdapter
import androidx.room.RoomDatabase
import androidx.room.coroutines.createFlow
import androidx.room.util.getColumnIndexOrThrow
import androidx.room.util.performSuspending
import androidx.sqlite.SQLiteStatement
import com.example.inventoryappmultimod.core.database.local.entity.ProductEntity
import javax.`annotation`.processing.Generated
import kotlin.Boolean
import kotlin.Double
import kotlin.Float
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
public class ProductDao_Impl(
  __db: RoomDatabase,
) : ProductDao {
  private val __db: RoomDatabase

  private val __insertAdapterOfProductEntity: EntityInsertAdapter<ProductEntity>

  private val __deleteAdapterOfProductEntity: EntityDeleteOrUpdateAdapter<ProductEntity>

  private val __updateAdapterOfProductEntity: EntityDeleteOrUpdateAdapter<ProductEntity>
  init {
    this.__db = __db
    this.__insertAdapterOfProductEntity = object : EntityInsertAdapter<ProductEntity>() {
      protected override fun createQuery(): String =
          "INSERT OR REPLACE INTO `products` (`id`,`businessId`,`name`,`description`,`barcode`,`categoryId`,`salePrice`,`weightedAverageCost`,`currentStock`,`minStockAlert`,`photoUri`,`photoCropX`,`photoCropY`,`photoCropScale`,`createdAt`,`updatedAt`,`remoteId`,`syncedAt`,`pendingSync`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: ProductEntity) {
        statement.bindText(1, entity.id)
        statement.bindText(2, entity.businessId)
        statement.bindText(3, entity.name)
        val _tmpDescription: String? = entity.description
        if (_tmpDescription == null) {
          statement.bindNull(4)
        } else {
          statement.bindText(4, _tmpDescription)
        }
        val _tmpBarcode: String? = entity.barcode
        if (_tmpBarcode == null) {
          statement.bindNull(5)
        } else {
          statement.bindText(5, _tmpBarcode)
        }
        val _tmpCategoryId: String? = entity.categoryId
        if (_tmpCategoryId == null) {
          statement.bindNull(6)
        } else {
          statement.bindText(6, _tmpCategoryId)
        }
        statement.bindDouble(7, entity.salePrice)
        statement.bindDouble(8, entity.weightedAverageCost)
        statement.bindDouble(9, entity.currentStock)
        statement.bindDouble(10, entity.minStockAlert)
        val _tmpPhotoUri: String? = entity.photoUri
        if (_tmpPhotoUri == null) {
          statement.bindNull(11)
        } else {
          statement.bindText(11, _tmpPhotoUri)
        }
        val _tmpPhotoCropX: Float? = entity.photoCropX
        if (_tmpPhotoCropX == null) {
          statement.bindNull(12)
        } else {
          statement.bindDouble(12, _tmpPhotoCropX.toDouble())
        }
        val _tmpPhotoCropY: Float? = entity.photoCropY
        if (_tmpPhotoCropY == null) {
          statement.bindNull(13)
        } else {
          statement.bindDouble(13, _tmpPhotoCropY.toDouble())
        }
        val _tmpPhotoCropScale: Float? = entity.photoCropScale
        if (_tmpPhotoCropScale == null) {
          statement.bindNull(14)
        } else {
          statement.bindDouble(14, _tmpPhotoCropScale.toDouble())
        }
        statement.bindLong(15, entity.createdAt)
        statement.bindLong(16, entity.updatedAt)
        val _tmpRemoteId: String? = entity.remoteId
        if (_tmpRemoteId == null) {
          statement.bindNull(17)
        } else {
          statement.bindText(17, _tmpRemoteId)
        }
        val _tmpSyncedAt: Long? = entity.syncedAt
        if (_tmpSyncedAt == null) {
          statement.bindNull(18)
        } else {
          statement.bindLong(18, _tmpSyncedAt)
        }
        val _tmp: Int = if (entity.pendingSync) 1 else 0
        statement.bindLong(19, _tmp.toLong())
      }
    }
    this.__deleteAdapterOfProductEntity = object : EntityDeleteOrUpdateAdapter<ProductEntity>() {
      protected override fun createQuery(): String = "DELETE FROM `products` WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: ProductEntity) {
        statement.bindText(1, entity.id)
      }
    }
    this.__updateAdapterOfProductEntity = object : EntityDeleteOrUpdateAdapter<ProductEntity>() {
      protected override fun createQuery(): String =
          "UPDATE OR ABORT `products` SET `id` = ?,`businessId` = ?,`name` = ?,`description` = ?,`barcode` = ?,`categoryId` = ?,`salePrice` = ?,`weightedAverageCost` = ?,`currentStock` = ?,`minStockAlert` = ?,`photoUri` = ?,`photoCropX` = ?,`photoCropY` = ?,`photoCropScale` = ?,`createdAt` = ?,`updatedAt` = ?,`remoteId` = ?,`syncedAt` = ?,`pendingSync` = ? WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: ProductEntity) {
        statement.bindText(1, entity.id)
        statement.bindText(2, entity.businessId)
        statement.bindText(3, entity.name)
        val _tmpDescription: String? = entity.description
        if (_tmpDescription == null) {
          statement.bindNull(4)
        } else {
          statement.bindText(4, _tmpDescription)
        }
        val _tmpBarcode: String? = entity.barcode
        if (_tmpBarcode == null) {
          statement.bindNull(5)
        } else {
          statement.bindText(5, _tmpBarcode)
        }
        val _tmpCategoryId: String? = entity.categoryId
        if (_tmpCategoryId == null) {
          statement.bindNull(6)
        } else {
          statement.bindText(6, _tmpCategoryId)
        }
        statement.bindDouble(7, entity.salePrice)
        statement.bindDouble(8, entity.weightedAverageCost)
        statement.bindDouble(9, entity.currentStock)
        statement.bindDouble(10, entity.minStockAlert)
        val _tmpPhotoUri: String? = entity.photoUri
        if (_tmpPhotoUri == null) {
          statement.bindNull(11)
        } else {
          statement.bindText(11, _tmpPhotoUri)
        }
        val _tmpPhotoCropX: Float? = entity.photoCropX
        if (_tmpPhotoCropX == null) {
          statement.bindNull(12)
        } else {
          statement.bindDouble(12, _tmpPhotoCropX.toDouble())
        }
        val _tmpPhotoCropY: Float? = entity.photoCropY
        if (_tmpPhotoCropY == null) {
          statement.bindNull(13)
        } else {
          statement.bindDouble(13, _tmpPhotoCropY.toDouble())
        }
        val _tmpPhotoCropScale: Float? = entity.photoCropScale
        if (_tmpPhotoCropScale == null) {
          statement.bindNull(14)
        } else {
          statement.bindDouble(14, _tmpPhotoCropScale.toDouble())
        }
        statement.bindLong(15, entity.createdAt)
        statement.bindLong(16, entity.updatedAt)
        val _tmpRemoteId: String? = entity.remoteId
        if (_tmpRemoteId == null) {
          statement.bindNull(17)
        } else {
          statement.bindText(17, _tmpRemoteId)
        }
        val _tmpSyncedAt: Long? = entity.syncedAt
        if (_tmpSyncedAt == null) {
          statement.bindNull(18)
        } else {
          statement.bindLong(18, _tmpSyncedAt)
        }
        val _tmp: Int = if (entity.pendingSync) 1 else 0
        statement.bindLong(19, _tmp.toLong())
        statement.bindText(20, entity.id)
      }
    }
  }

  public override suspend fun insert(product: ProductEntity): Unit = performSuspending(__db, false,
      true) { _connection ->
    __insertAdapterOfProductEntity.insert(_connection, product)
  }

  public override suspend fun delete(product: ProductEntity): Unit = performSuspending(__db, false,
      true) { _connection ->
    __deleteAdapterOfProductEntity.handle(_connection, product)
  }

  public override suspend fun update(product: ProductEntity): Unit = performSuspending(__db, false,
      true) { _connection ->
    __updateAdapterOfProductEntity.handle(_connection, product)
  }

  public override fun getByBusinessId(businessId: String): Flow<List<ProductEntity>> {
    val _sql: String = "SELECT * FROM products WHERE businessId = ? ORDER BY name ASC"
    return createFlow(__db, false, arrayOf("products")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, businessId)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfBusinessId: Int = getColumnIndexOrThrow(_stmt, "businessId")
        val _columnIndexOfName: Int = getColumnIndexOrThrow(_stmt, "name")
        val _columnIndexOfDescription: Int = getColumnIndexOrThrow(_stmt, "description")
        val _columnIndexOfBarcode: Int = getColumnIndexOrThrow(_stmt, "barcode")
        val _columnIndexOfCategoryId: Int = getColumnIndexOrThrow(_stmt, "categoryId")
        val _columnIndexOfSalePrice: Int = getColumnIndexOrThrow(_stmt, "salePrice")
        val _columnIndexOfWeightedAverageCost: Int = getColumnIndexOrThrow(_stmt,
            "weightedAverageCost")
        val _columnIndexOfCurrentStock: Int = getColumnIndexOrThrow(_stmt, "currentStock")
        val _columnIndexOfMinStockAlert: Int = getColumnIndexOrThrow(_stmt, "minStockAlert")
        val _columnIndexOfPhotoUri: Int = getColumnIndexOrThrow(_stmt, "photoUri")
        val _columnIndexOfPhotoCropX: Int = getColumnIndexOrThrow(_stmt, "photoCropX")
        val _columnIndexOfPhotoCropY: Int = getColumnIndexOrThrow(_stmt, "photoCropY")
        val _columnIndexOfPhotoCropScale: Int = getColumnIndexOrThrow(_stmt, "photoCropScale")
        val _columnIndexOfCreatedAt: Int = getColumnIndexOrThrow(_stmt, "createdAt")
        val _columnIndexOfUpdatedAt: Int = getColumnIndexOrThrow(_stmt, "updatedAt")
        val _columnIndexOfRemoteId: Int = getColumnIndexOrThrow(_stmt, "remoteId")
        val _columnIndexOfSyncedAt: Int = getColumnIndexOrThrow(_stmt, "syncedAt")
        val _columnIndexOfPendingSync: Int = getColumnIndexOrThrow(_stmt, "pendingSync")
        val _result: MutableList<ProductEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item: ProductEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpBusinessId: String
          _tmpBusinessId = _stmt.getText(_columnIndexOfBusinessId)
          val _tmpName: String
          _tmpName = _stmt.getText(_columnIndexOfName)
          val _tmpDescription: String?
          if (_stmt.isNull(_columnIndexOfDescription)) {
            _tmpDescription = null
          } else {
            _tmpDescription = _stmt.getText(_columnIndexOfDescription)
          }
          val _tmpBarcode: String?
          if (_stmt.isNull(_columnIndexOfBarcode)) {
            _tmpBarcode = null
          } else {
            _tmpBarcode = _stmt.getText(_columnIndexOfBarcode)
          }
          val _tmpCategoryId: String?
          if (_stmt.isNull(_columnIndexOfCategoryId)) {
            _tmpCategoryId = null
          } else {
            _tmpCategoryId = _stmt.getText(_columnIndexOfCategoryId)
          }
          val _tmpSalePrice: Double
          _tmpSalePrice = _stmt.getDouble(_columnIndexOfSalePrice)
          val _tmpWeightedAverageCost: Double
          _tmpWeightedAverageCost = _stmt.getDouble(_columnIndexOfWeightedAverageCost)
          val _tmpCurrentStock: Double
          _tmpCurrentStock = _stmt.getDouble(_columnIndexOfCurrentStock)
          val _tmpMinStockAlert: Double
          _tmpMinStockAlert = _stmt.getDouble(_columnIndexOfMinStockAlert)
          val _tmpPhotoUri: String?
          if (_stmt.isNull(_columnIndexOfPhotoUri)) {
            _tmpPhotoUri = null
          } else {
            _tmpPhotoUri = _stmt.getText(_columnIndexOfPhotoUri)
          }
          val _tmpPhotoCropX: Float?
          if (_stmt.isNull(_columnIndexOfPhotoCropX)) {
            _tmpPhotoCropX = null
          } else {
            _tmpPhotoCropX = _stmt.getDouble(_columnIndexOfPhotoCropX).toFloat()
          }
          val _tmpPhotoCropY: Float?
          if (_stmt.isNull(_columnIndexOfPhotoCropY)) {
            _tmpPhotoCropY = null
          } else {
            _tmpPhotoCropY = _stmt.getDouble(_columnIndexOfPhotoCropY).toFloat()
          }
          val _tmpPhotoCropScale: Float?
          if (_stmt.isNull(_columnIndexOfPhotoCropScale)) {
            _tmpPhotoCropScale = null
          } else {
            _tmpPhotoCropScale = _stmt.getDouble(_columnIndexOfPhotoCropScale).toFloat()
          }
          val _tmpCreatedAt: Long
          _tmpCreatedAt = _stmt.getLong(_columnIndexOfCreatedAt)
          val _tmpUpdatedAt: Long
          _tmpUpdatedAt = _stmt.getLong(_columnIndexOfUpdatedAt)
          val _tmpRemoteId: String?
          if (_stmt.isNull(_columnIndexOfRemoteId)) {
            _tmpRemoteId = null
          } else {
            _tmpRemoteId = _stmt.getText(_columnIndexOfRemoteId)
          }
          val _tmpSyncedAt: Long?
          if (_stmt.isNull(_columnIndexOfSyncedAt)) {
            _tmpSyncedAt = null
          } else {
            _tmpSyncedAt = _stmt.getLong(_columnIndexOfSyncedAt)
          }
          val _tmpPendingSync: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfPendingSync).toInt()
          _tmpPendingSync = _tmp != 0
          _item =
              ProductEntity(_tmpId,_tmpBusinessId,_tmpName,_tmpDescription,_tmpBarcode,_tmpCategoryId,_tmpSalePrice,_tmpWeightedAverageCost,_tmpCurrentStock,_tmpMinStockAlert,_tmpPhotoUri,_tmpPhotoCropX,_tmpPhotoCropY,_tmpPhotoCropScale,_tmpCreatedAt,_tmpUpdatedAt,_tmpRemoteId,_tmpSyncedAt,_tmpPendingSync)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun getById(id: String): Flow<ProductEntity?> {
    val _sql: String = "SELECT * FROM products WHERE id = ? LIMIT 1"
    return createFlow(__db, false, arrayOf("products")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, id)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfBusinessId: Int = getColumnIndexOrThrow(_stmt, "businessId")
        val _columnIndexOfName: Int = getColumnIndexOrThrow(_stmt, "name")
        val _columnIndexOfDescription: Int = getColumnIndexOrThrow(_stmt, "description")
        val _columnIndexOfBarcode: Int = getColumnIndexOrThrow(_stmt, "barcode")
        val _columnIndexOfCategoryId: Int = getColumnIndexOrThrow(_stmt, "categoryId")
        val _columnIndexOfSalePrice: Int = getColumnIndexOrThrow(_stmt, "salePrice")
        val _columnIndexOfWeightedAverageCost: Int = getColumnIndexOrThrow(_stmt,
            "weightedAverageCost")
        val _columnIndexOfCurrentStock: Int = getColumnIndexOrThrow(_stmt, "currentStock")
        val _columnIndexOfMinStockAlert: Int = getColumnIndexOrThrow(_stmt, "minStockAlert")
        val _columnIndexOfPhotoUri: Int = getColumnIndexOrThrow(_stmt, "photoUri")
        val _columnIndexOfPhotoCropX: Int = getColumnIndexOrThrow(_stmt, "photoCropX")
        val _columnIndexOfPhotoCropY: Int = getColumnIndexOrThrow(_stmt, "photoCropY")
        val _columnIndexOfPhotoCropScale: Int = getColumnIndexOrThrow(_stmt, "photoCropScale")
        val _columnIndexOfCreatedAt: Int = getColumnIndexOrThrow(_stmt, "createdAt")
        val _columnIndexOfUpdatedAt: Int = getColumnIndexOrThrow(_stmt, "updatedAt")
        val _columnIndexOfRemoteId: Int = getColumnIndexOrThrow(_stmt, "remoteId")
        val _columnIndexOfSyncedAt: Int = getColumnIndexOrThrow(_stmt, "syncedAt")
        val _columnIndexOfPendingSync: Int = getColumnIndexOrThrow(_stmt, "pendingSync")
        val _result: ProductEntity?
        if (_stmt.step()) {
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpBusinessId: String
          _tmpBusinessId = _stmt.getText(_columnIndexOfBusinessId)
          val _tmpName: String
          _tmpName = _stmt.getText(_columnIndexOfName)
          val _tmpDescription: String?
          if (_stmt.isNull(_columnIndexOfDescription)) {
            _tmpDescription = null
          } else {
            _tmpDescription = _stmt.getText(_columnIndexOfDescription)
          }
          val _tmpBarcode: String?
          if (_stmt.isNull(_columnIndexOfBarcode)) {
            _tmpBarcode = null
          } else {
            _tmpBarcode = _stmt.getText(_columnIndexOfBarcode)
          }
          val _tmpCategoryId: String?
          if (_stmt.isNull(_columnIndexOfCategoryId)) {
            _tmpCategoryId = null
          } else {
            _tmpCategoryId = _stmt.getText(_columnIndexOfCategoryId)
          }
          val _tmpSalePrice: Double
          _tmpSalePrice = _stmt.getDouble(_columnIndexOfSalePrice)
          val _tmpWeightedAverageCost: Double
          _tmpWeightedAverageCost = _stmt.getDouble(_columnIndexOfWeightedAverageCost)
          val _tmpCurrentStock: Double
          _tmpCurrentStock = _stmt.getDouble(_columnIndexOfCurrentStock)
          val _tmpMinStockAlert: Double
          _tmpMinStockAlert = _stmt.getDouble(_columnIndexOfMinStockAlert)
          val _tmpPhotoUri: String?
          if (_stmt.isNull(_columnIndexOfPhotoUri)) {
            _tmpPhotoUri = null
          } else {
            _tmpPhotoUri = _stmt.getText(_columnIndexOfPhotoUri)
          }
          val _tmpPhotoCropX: Float?
          if (_stmt.isNull(_columnIndexOfPhotoCropX)) {
            _tmpPhotoCropX = null
          } else {
            _tmpPhotoCropX = _stmt.getDouble(_columnIndexOfPhotoCropX).toFloat()
          }
          val _tmpPhotoCropY: Float?
          if (_stmt.isNull(_columnIndexOfPhotoCropY)) {
            _tmpPhotoCropY = null
          } else {
            _tmpPhotoCropY = _stmt.getDouble(_columnIndexOfPhotoCropY).toFloat()
          }
          val _tmpPhotoCropScale: Float?
          if (_stmt.isNull(_columnIndexOfPhotoCropScale)) {
            _tmpPhotoCropScale = null
          } else {
            _tmpPhotoCropScale = _stmt.getDouble(_columnIndexOfPhotoCropScale).toFloat()
          }
          val _tmpCreatedAt: Long
          _tmpCreatedAt = _stmt.getLong(_columnIndexOfCreatedAt)
          val _tmpUpdatedAt: Long
          _tmpUpdatedAt = _stmt.getLong(_columnIndexOfUpdatedAt)
          val _tmpRemoteId: String?
          if (_stmt.isNull(_columnIndexOfRemoteId)) {
            _tmpRemoteId = null
          } else {
            _tmpRemoteId = _stmt.getText(_columnIndexOfRemoteId)
          }
          val _tmpSyncedAt: Long?
          if (_stmt.isNull(_columnIndexOfSyncedAt)) {
            _tmpSyncedAt = null
          } else {
            _tmpSyncedAt = _stmt.getLong(_columnIndexOfSyncedAt)
          }
          val _tmpPendingSync: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfPendingSync).toInt()
          _tmpPendingSync = _tmp != 0
          _result =
              ProductEntity(_tmpId,_tmpBusinessId,_tmpName,_tmpDescription,_tmpBarcode,_tmpCategoryId,_tmpSalePrice,_tmpWeightedAverageCost,_tmpCurrentStock,_tmpMinStockAlert,_tmpPhotoUri,_tmpPhotoCropX,_tmpPhotoCropY,_tmpPhotoCropScale,_tmpCreatedAt,_tmpUpdatedAt,_tmpRemoteId,_tmpSyncedAt,_tmpPendingSync)
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun getByBarcode(businessId: String, barcode: String): ProductEntity? {
    val _sql: String = "SELECT * FROM products WHERE businessId = ? AND barcode = ? LIMIT 1"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, businessId)
        _argIndex = 2
        _stmt.bindText(_argIndex, barcode)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfBusinessId: Int = getColumnIndexOrThrow(_stmt, "businessId")
        val _columnIndexOfName: Int = getColumnIndexOrThrow(_stmt, "name")
        val _columnIndexOfDescription: Int = getColumnIndexOrThrow(_stmt, "description")
        val _columnIndexOfBarcode: Int = getColumnIndexOrThrow(_stmt, "barcode")
        val _columnIndexOfCategoryId: Int = getColumnIndexOrThrow(_stmt, "categoryId")
        val _columnIndexOfSalePrice: Int = getColumnIndexOrThrow(_stmt, "salePrice")
        val _columnIndexOfWeightedAverageCost: Int = getColumnIndexOrThrow(_stmt,
            "weightedAverageCost")
        val _columnIndexOfCurrentStock: Int = getColumnIndexOrThrow(_stmt, "currentStock")
        val _columnIndexOfMinStockAlert: Int = getColumnIndexOrThrow(_stmt, "minStockAlert")
        val _columnIndexOfPhotoUri: Int = getColumnIndexOrThrow(_stmt, "photoUri")
        val _columnIndexOfPhotoCropX: Int = getColumnIndexOrThrow(_stmt, "photoCropX")
        val _columnIndexOfPhotoCropY: Int = getColumnIndexOrThrow(_stmt, "photoCropY")
        val _columnIndexOfPhotoCropScale: Int = getColumnIndexOrThrow(_stmt, "photoCropScale")
        val _columnIndexOfCreatedAt: Int = getColumnIndexOrThrow(_stmt, "createdAt")
        val _columnIndexOfUpdatedAt: Int = getColumnIndexOrThrow(_stmt, "updatedAt")
        val _columnIndexOfRemoteId: Int = getColumnIndexOrThrow(_stmt, "remoteId")
        val _columnIndexOfSyncedAt: Int = getColumnIndexOrThrow(_stmt, "syncedAt")
        val _columnIndexOfPendingSync: Int = getColumnIndexOrThrow(_stmt, "pendingSync")
        val _result: ProductEntity?
        if (_stmt.step()) {
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpBusinessId: String
          _tmpBusinessId = _stmt.getText(_columnIndexOfBusinessId)
          val _tmpName: String
          _tmpName = _stmt.getText(_columnIndexOfName)
          val _tmpDescription: String?
          if (_stmt.isNull(_columnIndexOfDescription)) {
            _tmpDescription = null
          } else {
            _tmpDescription = _stmt.getText(_columnIndexOfDescription)
          }
          val _tmpBarcode: String?
          if (_stmt.isNull(_columnIndexOfBarcode)) {
            _tmpBarcode = null
          } else {
            _tmpBarcode = _stmt.getText(_columnIndexOfBarcode)
          }
          val _tmpCategoryId: String?
          if (_stmt.isNull(_columnIndexOfCategoryId)) {
            _tmpCategoryId = null
          } else {
            _tmpCategoryId = _stmt.getText(_columnIndexOfCategoryId)
          }
          val _tmpSalePrice: Double
          _tmpSalePrice = _stmt.getDouble(_columnIndexOfSalePrice)
          val _tmpWeightedAverageCost: Double
          _tmpWeightedAverageCost = _stmt.getDouble(_columnIndexOfWeightedAverageCost)
          val _tmpCurrentStock: Double
          _tmpCurrentStock = _stmt.getDouble(_columnIndexOfCurrentStock)
          val _tmpMinStockAlert: Double
          _tmpMinStockAlert = _stmt.getDouble(_columnIndexOfMinStockAlert)
          val _tmpPhotoUri: String?
          if (_stmt.isNull(_columnIndexOfPhotoUri)) {
            _tmpPhotoUri = null
          } else {
            _tmpPhotoUri = _stmt.getText(_columnIndexOfPhotoUri)
          }
          val _tmpPhotoCropX: Float?
          if (_stmt.isNull(_columnIndexOfPhotoCropX)) {
            _tmpPhotoCropX = null
          } else {
            _tmpPhotoCropX = _stmt.getDouble(_columnIndexOfPhotoCropX).toFloat()
          }
          val _tmpPhotoCropY: Float?
          if (_stmt.isNull(_columnIndexOfPhotoCropY)) {
            _tmpPhotoCropY = null
          } else {
            _tmpPhotoCropY = _stmt.getDouble(_columnIndexOfPhotoCropY).toFloat()
          }
          val _tmpPhotoCropScale: Float?
          if (_stmt.isNull(_columnIndexOfPhotoCropScale)) {
            _tmpPhotoCropScale = null
          } else {
            _tmpPhotoCropScale = _stmt.getDouble(_columnIndexOfPhotoCropScale).toFloat()
          }
          val _tmpCreatedAt: Long
          _tmpCreatedAt = _stmt.getLong(_columnIndexOfCreatedAt)
          val _tmpUpdatedAt: Long
          _tmpUpdatedAt = _stmt.getLong(_columnIndexOfUpdatedAt)
          val _tmpRemoteId: String?
          if (_stmt.isNull(_columnIndexOfRemoteId)) {
            _tmpRemoteId = null
          } else {
            _tmpRemoteId = _stmt.getText(_columnIndexOfRemoteId)
          }
          val _tmpSyncedAt: Long?
          if (_stmt.isNull(_columnIndexOfSyncedAt)) {
            _tmpSyncedAt = null
          } else {
            _tmpSyncedAt = _stmt.getLong(_columnIndexOfSyncedAt)
          }
          val _tmpPendingSync: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfPendingSync).toInt()
          _tmpPendingSync = _tmp != 0
          _result =
              ProductEntity(_tmpId,_tmpBusinessId,_tmpName,_tmpDescription,_tmpBarcode,_tmpCategoryId,_tmpSalePrice,_tmpWeightedAverageCost,_tmpCurrentStock,_tmpMinStockAlert,_tmpPhotoUri,_tmpPhotoCropX,_tmpPhotoCropY,_tmpPhotoCropScale,_tmpCreatedAt,_tmpUpdatedAt,_tmpRemoteId,_tmpSyncedAt,_tmpPendingSync)
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun search(businessId: String, query: String): Flow<List<ProductEntity>> {
    val _sql: String = """
        |
        |        SELECT * FROM products
        |        WHERE businessId = ?
        |        AND (name LIKE '%' || ? || '%' OR barcode LIKE '%' || ? || '%')
        |        ORDER BY name ASC
        |        
        """.trimMargin()
    return createFlow(__db, false, arrayOf("products")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, businessId)
        _argIndex = 2
        _stmt.bindText(_argIndex, query)
        _argIndex = 3
        _stmt.bindText(_argIndex, query)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfBusinessId: Int = getColumnIndexOrThrow(_stmt, "businessId")
        val _columnIndexOfName: Int = getColumnIndexOrThrow(_stmt, "name")
        val _columnIndexOfDescription: Int = getColumnIndexOrThrow(_stmt, "description")
        val _columnIndexOfBarcode: Int = getColumnIndexOrThrow(_stmt, "barcode")
        val _columnIndexOfCategoryId: Int = getColumnIndexOrThrow(_stmt, "categoryId")
        val _columnIndexOfSalePrice: Int = getColumnIndexOrThrow(_stmt, "salePrice")
        val _columnIndexOfWeightedAverageCost: Int = getColumnIndexOrThrow(_stmt,
            "weightedAverageCost")
        val _columnIndexOfCurrentStock: Int = getColumnIndexOrThrow(_stmt, "currentStock")
        val _columnIndexOfMinStockAlert: Int = getColumnIndexOrThrow(_stmt, "minStockAlert")
        val _columnIndexOfPhotoUri: Int = getColumnIndexOrThrow(_stmt, "photoUri")
        val _columnIndexOfPhotoCropX: Int = getColumnIndexOrThrow(_stmt, "photoCropX")
        val _columnIndexOfPhotoCropY: Int = getColumnIndexOrThrow(_stmt, "photoCropY")
        val _columnIndexOfPhotoCropScale: Int = getColumnIndexOrThrow(_stmt, "photoCropScale")
        val _columnIndexOfCreatedAt: Int = getColumnIndexOrThrow(_stmt, "createdAt")
        val _columnIndexOfUpdatedAt: Int = getColumnIndexOrThrow(_stmt, "updatedAt")
        val _columnIndexOfRemoteId: Int = getColumnIndexOrThrow(_stmt, "remoteId")
        val _columnIndexOfSyncedAt: Int = getColumnIndexOrThrow(_stmt, "syncedAt")
        val _columnIndexOfPendingSync: Int = getColumnIndexOrThrow(_stmt, "pendingSync")
        val _result: MutableList<ProductEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item: ProductEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpBusinessId: String
          _tmpBusinessId = _stmt.getText(_columnIndexOfBusinessId)
          val _tmpName: String
          _tmpName = _stmt.getText(_columnIndexOfName)
          val _tmpDescription: String?
          if (_stmt.isNull(_columnIndexOfDescription)) {
            _tmpDescription = null
          } else {
            _tmpDescription = _stmt.getText(_columnIndexOfDescription)
          }
          val _tmpBarcode: String?
          if (_stmt.isNull(_columnIndexOfBarcode)) {
            _tmpBarcode = null
          } else {
            _tmpBarcode = _stmt.getText(_columnIndexOfBarcode)
          }
          val _tmpCategoryId: String?
          if (_stmt.isNull(_columnIndexOfCategoryId)) {
            _tmpCategoryId = null
          } else {
            _tmpCategoryId = _stmt.getText(_columnIndexOfCategoryId)
          }
          val _tmpSalePrice: Double
          _tmpSalePrice = _stmt.getDouble(_columnIndexOfSalePrice)
          val _tmpWeightedAverageCost: Double
          _tmpWeightedAverageCost = _stmt.getDouble(_columnIndexOfWeightedAverageCost)
          val _tmpCurrentStock: Double
          _tmpCurrentStock = _stmt.getDouble(_columnIndexOfCurrentStock)
          val _tmpMinStockAlert: Double
          _tmpMinStockAlert = _stmt.getDouble(_columnIndexOfMinStockAlert)
          val _tmpPhotoUri: String?
          if (_stmt.isNull(_columnIndexOfPhotoUri)) {
            _tmpPhotoUri = null
          } else {
            _tmpPhotoUri = _stmt.getText(_columnIndexOfPhotoUri)
          }
          val _tmpPhotoCropX: Float?
          if (_stmt.isNull(_columnIndexOfPhotoCropX)) {
            _tmpPhotoCropX = null
          } else {
            _tmpPhotoCropX = _stmt.getDouble(_columnIndexOfPhotoCropX).toFloat()
          }
          val _tmpPhotoCropY: Float?
          if (_stmt.isNull(_columnIndexOfPhotoCropY)) {
            _tmpPhotoCropY = null
          } else {
            _tmpPhotoCropY = _stmt.getDouble(_columnIndexOfPhotoCropY).toFloat()
          }
          val _tmpPhotoCropScale: Float?
          if (_stmt.isNull(_columnIndexOfPhotoCropScale)) {
            _tmpPhotoCropScale = null
          } else {
            _tmpPhotoCropScale = _stmt.getDouble(_columnIndexOfPhotoCropScale).toFloat()
          }
          val _tmpCreatedAt: Long
          _tmpCreatedAt = _stmt.getLong(_columnIndexOfCreatedAt)
          val _tmpUpdatedAt: Long
          _tmpUpdatedAt = _stmt.getLong(_columnIndexOfUpdatedAt)
          val _tmpRemoteId: String?
          if (_stmt.isNull(_columnIndexOfRemoteId)) {
            _tmpRemoteId = null
          } else {
            _tmpRemoteId = _stmt.getText(_columnIndexOfRemoteId)
          }
          val _tmpSyncedAt: Long?
          if (_stmt.isNull(_columnIndexOfSyncedAt)) {
            _tmpSyncedAt = null
          } else {
            _tmpSyncedAt = _stmt.getLong(_columnIndexOfSyncedAt)
          }
          val _tmpPendingSync: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfPendingSync).toInt()
          _tmpPendingSync = _tmp != 0
          _item =
              ProductEntity(_tmpId,_tmpBusinessId,_tmpName,_tmpDescription,_tmpBarcode,_tmpCategoryId,_tmpSalePrice,_tmpWeightedAverageCost,_tmpCurrentStock,_tmpMinStockAlert,_tmpPhotoUri,_tmpPhotoCropX,_tmpPhotoCropY,_tmpPhotoCropScale,_tmpCreatedAt,_tmpUpdatedAt,_tmpRemoteId,_tmpSyncedAt,_tmpPendingSync)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun getLowStock(businessId: String): Flow<List<ProductEntity>> {
    val _sql: String =
        "SELECT * FROM products WHERE businessId = ? AND currentStock <= minStockAlert ORDER BY name ASC"
    return createFlow(__db, false, arrayOf("products")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, businessId)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfBusinessId: Int = getColumnIndexOrThrow(_stmt, "businessId")
        val _columnIndexOfName: Int = getColumnIndexOrThrow(_stmt, "name")
        val _columnIndexOfDescription: Int = getColumnIndexOrThrow(_stmt, "description")
        val _columnIndexOfBarcode: Int = getColumnIndexOrThrow(_stmt, "barcode")
        val _columnIndexOfCategoryId: Int = getColumnIndexOrThrow(_stmt, "categoryId")
        val _columnIndexOfSalePrice: Int = getColumnIndexOrThrow(_stmt, "salePrice")
        val _columnIndexOfWeightedAverageCost: Int = getColumnIndexOrThrow(_stmt,
            "weightedAverageCost")
        val _columnIndexOfCurrentStock: Int = getColumnIndexOrThrow(_stmt, "currentStock")
        val _columnIndexOfMinStockAlert: Int = getColumnIndexOrThrow(_stmt, "minStockAlert")
        val _columnIndexOfPhotoUri: Int = getColumnIndexOrThrow(_stmt, "photoUri")
        val _columnIndexOfPhotoCropX: Int = getColumnIndexOrThrow(_stmt, "photoCropX")
        val _columnIndexOfPhotoCropY: Int = getColumnIndexOrThrow(_stmt, "photoCropY")
        val _columnIndexOfPhotoCropScale: Int = getColumnIndexOrThrow(_stmt, "photoCropScale")
        val _columnIndexOfCreatedAt: Int = getColumnIndexOrThrow(_stmt, "createdAt")
        val _columnIndexOfUpdatedAt: Int = getColumnIndexOrThrow(_stmt, "updatedAt")
        val _columnIndexOfRemoteId: Int = getColumnIndexOrThrow(_stmt, "remoteId")
        val _columnIndexOfSyncedAt: Int = getColumnIndexOrThrow(_stmt, "syncedAt")
        val _columnIndexOfPendingSync: Int = getColumnIndexOrThrow(_stmt, "pendingSync")
        val _result: MutableList<ProductEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item: ProductEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpBusinessId: String
          _tmpBusinessId = _stmt.getText(_columnIndexOfBusinessId)
          val _tmpName: String
          _tmpName = _stmt.getText(_columnIndexOfName)
          val _tmpDescription: String?
          if (_stmt.isNull(_columnIndexOfDescription)) {
            _tmpDescription = null
          } else {
            _tmpDescription = _stmt.getText(_columnIndexOfDescription)
          }
          val _tmpBarcode: String?
          if (_stmt.isNull(_columnIndexOfBarcode)) {
            _tmpBarcode = null
          } else {
            _tmpBarcode = _stmt.getText(_columnIndexOfBarcode)
          }
          val _tmpCategoryId: String?
          if (_stmt.isNull(_columnIndexOfCategoryId)) {
            _tmpCategoryId = null
          } else {
            _tmpCategoryId = _stmt.getText(_columnIndexOfCategoryId)
          }
          val _tmpSalePrice: Double
          _tmpSalePrice = _stmt.getDouble(_columnIndexOfSalePrice)
          val _tmpWeightedAverageCost: Double
          _tmpWeightedAverageCost = _stmt.getDouble(_columnIndexOfWeightedAverageCost)
          val _tmpCurrentStock: Double
          _tmpCurrentStock = _stmt.getDouble(_columnIndexOfCurrentStock)
          val _tmpMinStockAlert: Double
          _tmpMinStockAlert = _stmt.getDouble(_columnIndexOfMinStockAlert)
          val _tmpPhotoUri: String?
          if (_stmt.isNull(_columnIndexOfPhotoUri)) {
            _tmpPhotoUri = null
          } else {
            _tmpPhotoUri = _stmt.getText(_columnIndexOfPhotoUri)
          }
          val _tmpPhotoCropX: Float?
          if (_stmt.isNull(_columnIndexOfPhotoCropX)) {
            _tmpPhotoCropX = null
          } else {
            _tmpPhotoCropX = _stmt.getDouble(_columnIndexOfPhotoCropX).toFloat()
          }
          val _tmpPhotoCropY: Float?
          if (_stmt.isNull(_columnIndexOfPhotoCropY)) {
            _tmpPhotoCropY = null
          } else {
            _tmpPhotoCropY = _stmt.getDouble(_columnIndexOfPhotoCropY).toFloat()
          }
          val _tmpPhotoCropScale: Float?
          if (_stmt.isNull(_columnIndexOfPhotoCropScale)) {
            _tmpPhotoCropScale = null
          } else {
            _tmpPhotoCropScale = _stmt.getDouble(_columnIndexOfPhotoCropScale).toFloat()
          }
          val _tmpCreatedAt: Long
          _tmpCreatedAt = _stmt.getLong(_columnIndexOfCreatedAt)
          val _tmpUpdatedAt: Long
          _tmpUpdatedAt = _stmt.getLong(_columnIndexOfUpdatedAt)
          val _tmpRemoteId: String?
          if (_stmt.isNull(_columnIndexOfRemoteId)) {
            _tmpRemoteId = null
          } else {
            _tmpRemoteId = _stmt.getText(_columnIndexOfRemoteId)
          }
          val _tmpSyncedAt: Long?
          if (_stmt.isNull(_columnIndexOfSyncedAt)) {
            _tmpSyncedAt = null
          } else {
            _tmpSyncedAt = _stmt.getLong(_columnIndexOfSyncedAt)
          }
          val _tmpPendingSync: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfPendingSync).toInt()
          _tmpPendingSync = _tmp != 0
          _item =
              ProductEntity(_tmpId,_tmpBusinessId,_tmpName,_tmpDescription,_tmpBarcode,_tmpCategoryId,_tmpSalePrice,_tmpWeightedAverageCost,_tmpCurrentStock,_tmpMinStockAlert,_tmpPhotoUri,_tmpPhotoCropX,_tmpPhotoCropY,_tmpPhotoCropScale,_tmpCreatedAt,_tmpUpdatedAt,_tmpRemoteId,_tmpSyncedAt,_tmpPendingSync)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun getByCategory(businessId: String, categoryId: String):
      Flow<List<ProductEntity>> {
    val _sql: String =
        "SELECT * FROM products WHERE businessId = ? AND categoryId = ? ORDER BY name ASC"
    return createFlow(__db, false, arrayOf("products")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, businessId)
        _argIndex = 2
        _stmt.bindText(_argIndex, categoryId)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfBusinessId: Int = getColumnIndexOrThrow(_stmt, "businessId")
        val _columnIndexOfName: Int = getColumnIndexOrThrow(_stmt, "name")
        val _columnIndexOfDescription: Int = getColumnIndexOrThrow(_stmt, "description")
        val _columnIndexOfBarcode: Int = getColumnIndexOrThrow(_stmt, "barcode")
        val _columnIndexOfCategoryId: Int = getColumnIndexOrThrow(_stmt, "categoryId")
        val _columnIndexOfSalePrice: Int = getColumnIndexOrThrow(_stmt, "salePrice")
        val _columnIndexOfWeightedAverageCost: Int = getColumnIndexOrThrow(_stmt,
            "weightedAverageCost")
        val _columnIndexOfCurrentStock: Int = getColumnIndexOrThrow(_stmt, "currentStock")
        val _columnIndexOfMinStockAlert: Int = getColumnIndexOrThrow(_stmt, "minStockAlert")
        val _columnIndexOfPhotoUri: Int = getColumnIndexOrThrow(_stmt, "photoUri")
        val _columnIndexOfPhotoCropX: Int = getColumnIndexOrThrow(_stmt, "photoCropX")
        val _columnIndexOfPhotoCropY: Int = getColumnIndexOrThrow(_stmt, "photoCropY")
        val _columnIndexOfPhotoCropScale: Int = getColumnIndexOrThrow(_stmt, "photoCropScale")
        val _columnIndexOfCreatedAt: Int = getColumnIndexOrThrow(_stmt, "createdAt")
        val _columnIndexOfUpdatedAt: Int = getColumnIndexOrThrow(_stmt, "updatedAt")
        val _columnIndexOfRemoteId: Int = getColumnIndexOrThrow(_stmt, "remoteId")
        val _columnIndexOfSyncedAt: Int = getColumnIndexOrThrow(_stmt, "syncedAt")
        val _columnIndexOfPendingSync: Int = getColumnIndexOrThrow(_stmt, "pendingSync")
        val _result: MutableList<ProductEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item: ProductEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpBusinessId: String
          _tmpBusinessId = _stmt.getText(_columnIndexOfBusinessId)
          val _tmpName: String
          _tmpName = _stmt.getText(_columnIndexOfName)
          val _tmpDescription: String?
          if (_stmt.isNull(_columnIndexOfDescription)) {
            _tmpDescription = null
          } else {
            _tmpDescription = _stmt.getText(_columnIndexOfDescription)
          }
          val _tmpBarcode: String?
          if (_stmt.isNull(_columnIndexOfBarcode)) {
            _tmpBarcode = null
          } else {
            _tmpBarcode = _stmt.getText(_columnIndexOfBarcode)
          }
          val _tmpCategoryId: String?
          if (_stmt.isNull(_columnIndexOfCategoryId)) {
            _tmpCategoryId = null
          } else {
            _tmpCategoryId = _stmt.getText(_columnIndexOfCategoryId)
          }
          val _tmpSalePrice: Double
          _tmpSalePrice = _stmt.getDouble(_columnIndexOfSalePrice)
          val _tmpWeightedAverageCost: Double
          _tmpWeightedAverageCost = _stmt.getDouble(_columnIndexOfWeightedAverageCost)
          val _tmpCurrentStock: Double
          _tmpCurrentStock = _stmt.getDouble(_columnIndexOfCurrentStock)
          val _tmpMinStockAlert: Double
          _tmpMinStockAlert = _stmt.getDouble(_columnIndexOfMinStockAlert)
          val _tmpPhotoUri: String?
          if (_stmt.isNull(_columnIndexOfPhotoUri)) {
            _tmpPhotoUri = null
          } else {
            _tmpPhotoUri = _stmt.getText(_columnIndexOfPhotoUri)
          }
          val _tmpPhotoCropX: Float?
          if (_stmt.isNull(_columnIndexOfPhotoCropX)) {
            _tmpPhotoCropX = null
          } else {
            _tmpPhotoCropX = _stmt.getDouble(_columnIndexOfPhotoCropX).toFloat()
          }
          val _tmpPhotoCropY: Float?
          if (_stmt.isNull(_columnIndexOfPhotoCropY)) {
            _tmpPhotoCropY = null
          } else {
            _tmpPhotoCropY = _stmt.getDouble(_columnIndexOfPhotoCropY).toFloat()
          }
          val _tmpPhotoCropScale: Float?
          if (_stmt.isNull(_columnIndexOfPhotoCropScale)) {
            _tmpPhotoCropScale = null
          } else {
            _tmpPhotoCropScale = _stmt.getDouble(_columnIndexOfPhotoCropScale).toFloat()
          }
          val _tmpCreatedAt: Long
          _tmpCreatedAt = _stmt.getLong(_columnIndexOfCreatedAt)
          val _tmpUpdatedAt: Long
          _tmpUpdatedAt = _stmt.getLong(_columnIndexOfUpdatedAt)
          val _tmpRemoteId: String?
          if (_stmt.isNull(_columnIndexOfRemoteId)) {
            _tmpRemoteId = null
          } else {
            _tmpRemoteId = _stmt.getText(_columnIndexOfRemoteId)
          }
          val _tmpSyncedAt: Long?
          if (_stmt.isNull(_columnIndexOfSyncedAt)) {
            _tmpSyncedAt = null
          } else {
            _tmpSyncedAt = _stmt.getLong(_columnIndexOfSyncedAt)
          }
          val _tmpPendingSync: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfPendingSync).toInt()
          _tmpPendingSync = _tmp != 0
          _item =
              ProductEntity(_tmpId,_tmpBusinessId,_tmpName,_tmpDescription,_tmpBarcode,_tmpCategoryId,_tmpSalePrice,_tmpWeightedAverageCost,_tmpCurrentStock,_tmpMinStockAlert,_tmpPhotoUri,_tmpPhotoCropX,_tmpPhotoCropY,_tmpPhotoCropScale,_tmpCreatedAt,_tmpUpdatedAt,_tmpRemoteId,_tmpSyncedAt,_tmpPendingSync)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun getLowStockCount(businessId: String): Flow<Int> {
    val _sql: String = """
        |
        |        SELECT COUNT(*) FROM products 
        |        WHERE businessId = ? AND currentStock <= minStockAlert
        |    
        """.trimMargin()
    return createFlow(__db, false, arrayOf("products")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, businessId)
        val _result: Int
        if (_stmt.step()) {
          val _tmp: Int
          _tmp = _stmt.getLong(0).toInt()
          _result = _tmp
        } else {
          _result = 0
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun getInventoryCostValue(businessId: String): Flow<Double?> {
    val _sql: String = """
        |
        |        SELECT SUM(currentStock * weightedAverageCost) FROM products 
        |        WHERE businessId = ?
        |    
        """.trimMargin()
    return createFlow(__db, false, arrayOf("products")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, businessId)
        val _result: Double?
        if (_stmt.step()) {
          val _tmp: Double?
          if (_stmt.isNull(0)) {
            _tmp = null
          } else {
            _tmp = _stmt.getDouble(0)
          }
          _result = _tmp
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun getInventorySaleValue(businessId: String): Flow<Double?> {
    val _sql: String = """
        |
        |        SELECT SUM(currentStock * salePrice) FROM products 
        |        WHERE businessId = ?
        |    
        """.trimMargin()
    return createFlow(__db, false, arrayOf("products")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, businessId)
        val _result: Double?
        if (_stmt.step()) {
          val _tmp: Double?
          if (_stmt.isNull(0)) {
            _tmp = null
          } else {
            _tmp = _stmt.getDouble(0)
          }
          _result = _tmp
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun getTotalCount(businessId: String): Flow<Int> {
    val _sql: String = "SELECT COUNT(*) FROM products WHERE businessId = ?"
    return createFlow(__db, false, arrayOf("products")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, businessId)
        val _result: Int
        if (_stmt.step()) {
          val _tmp: Int
          _tmp = _stmt.getLong(0).toInt()
          _result = _tmp
        } else {
          _result = 0
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun deleteById(id: String) {
    val _sql: String = "DELETE FROM products WHERE id = ?"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, id)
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
