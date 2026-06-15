package com.example.inventoryappmultimod.core.database.local

import androidx.room.InvalidationTracker
import androidx.room.RoomOpenDelegate
import androidx.room.migration.AutoMigrationSpec
import androidx.room.migration.Migration
import androidx.room.util.TableInfo
import androidx.room.util.TableInfo.Companion.read
import androidx.room.util.dropFtsSyncTriggers
import androidx.sqlite.SQLiteConnection
import androidx.sqlite.execSQL
import com.example.inventoryappmultimod.core.database.local.dao.BusinessDao
import com.example.inventoryappmultimod.core.database.local.dao.BusinessDao_Impl
import com.example.inventoryappmultimod.core.database.local.dao.CategoryDao
import com.example.inventoryappmultimod.core.database.local.dao.CategoryDao_Impl
import com.example.inventoryappmultimod.core.database.local.dao.ProductDao
import com.example.inventoryappmultimod.core.database.local.dao.ProductDao_Impl
import com.example.inventoryappmultimod.core.database.local.dao.StockMovementDao
import com.example.inventoryappmultimod.core.database.local.dao.StockMovementDao_Impl
import com.example.inventoryappmultimod.core.database.local.dao.SyncQueueDao
import com.example.inventoryappmultimod.core.database.local.dao.SyncQueueDao_Impl
import javax.`annotation`.processing.Generated
import kotlin.Lazy
import kotlin.String
import kotlin.Suppress
import kotlin.collections.List
import kotlin.collections.Map
import kotlin.collections.MutableList
import kotlin.collections.MutableMap
import kotlin.collections.MutableSet
import kotlin.collections.Set
import kotlin.collections.mutableListOf
import kotlin.collections.mutableMapOf
import kotlin.collections.mutableSetOf
import kotlin.reflect.KClass

@Generated(value = ["androidx.room.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION", "REMOVAL"])
public class AppDatabase_Impl : AppDatabase() {
  private val _businessDao: Lazy<BusinessDao> = lazy {
    BusinessDao_Impl(this)
  }

  private val _categoryDao: Lazy<CategoryDao> = lazy {
    CategoryDao_Impl(this)
  }

  private val _productDao: Lazy<ProductDao> = lazy {
    ProductDao_Impl(this)
  }

  private val _stockMovementDao: Lazy<StockMovementDao> = lazy {
    StockMovementDao_Impl(this)
  }

  private val _syncQueueDao: Lazy<SyncQueueDao> = lazy {
    SyncQueueDao_Impl(this)
  }

  protected override fun createOpenDelegate(): RoomOpenDelegate {
    val _openDelegate: RoomOpenDelegate = object : RoomOpenDelegate(2,
        "dc2f543aa6d0509d11f3ff3319d978d1", "3dc53016acc079c61284616840583924") {
      public override fun createAllTables(connection: SQLiteConnection) {
        connection.execSQL("CREATE TABLE IF NOT EXISTS `businesses` (`id` TEXT NOT NULL, `name` TEXT NOT NULL, `description` TEXT, `currencySymbol` TEXT NOT NULL, `createdAt` INTEGER NOT NULL, `remoteId` TEXT, `syncedAt` INTEGER, `pendingSync` INTEGER NOT NULL, PRIMARY KEY(`id`))")
        connection.execSQL("CREATE TABLE IF NOT EXISTS `categories` (`id` TEXT NOT NULL, `businessId` TEXT NOT NULL, `name` TEXT NOT NULL, `createdAt` INTEGER NOT NULL, `remoteId` TEXT, `syncedAt` INTEGER, `pendingSync` INTEGER NOT NULL, PRIMARY KEY(`id`))")
        connection.execSQL("CREATE INDEX IF NOT EXISTS `index_categories_businessId` ON `categories` (`businessId`)")
        connection.execSQL("CREATE TABLE IF NOT EXISTS `products` (`id` TEXT NOT NULL, `businessId` TEXT NOT NULL, `name` TEXT NOT NULL, `description` TEXT, `barcode` TEXT, `categoryId` TEXT, `salePrice` REAL NOT NULL, `weightedAverageCost` REAL NOT NULL, `currentStock` REAL NOT NULL, `minStockAlert` REAL NOT NULL, `photoUri` TEXT, `photoCropX` REAL, `photoCropY` REAL, `photoCropScale` REAL, `createdAt` INTEGER NOT NULL, `updatedAt` INTEGER NOT NULL, `remoteId` TEXT, `syncedAt` INTEGER, `pendingSync` INTEGER NOT NULL, PRIMARY KEY(`id`), FOREIGN KEY(`categoryId`) REFERENCES `categories`(`id`) ON UPDATE NO ACTION ON DELETE SET NULL , FOREIGN KEY(`businessId`) REFERENCES `businesses`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )")
        connection.execSQL("CREATE INDEX IF NOT EXISTS `index_products_businessId` ON `products` (`businessId`)")
        connection.execSQL("CREATE INDEX IF NOT EXISTS `index_products_barcode` ON `products` (`barcode`)")
        connection.execSQL("CREATE INDEX IF NOT EXISTS `index_products_categoryId` ON `products` (`categoryId`)")
        connection.execSQL("CREATE TABLE IF NOT EXISTS `stock_movements` (`id` TEXT NOT NULL, `businessId` TEXT NOT NULL, `productId` TEXT NOT NULL, `type` TEXT NOT NULL, `quantity` REAL NOT NULL, `unitCostAtMoment` REAL NOT NULL, `unitSalePriceAtMoment` REAL NOT NULL, `totalProfit` REAL NOT NULL, `date` INTEGER NOT NULL, `note` TEXT, `createdAt` INTEGER NOT NULL, `remoteId` TEXT, `syncedAt` INTEGER, `pendingSync` INTEGER NOT NULL, PRIMARY KEY(`id`), FOREIGN KEY(`productId`) REFERENCES `products`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )")
        connection.execSQL("CREATE INDEX IF NOT EXISTS `index_stock_movements_businessId` ON `stock_movements` (`businessId`)")
        connection.execSQL("CREATE INDEX IF NOT EXISTS `index_stock_movements_productId` ON `stock_movements` (`productId`)")
        connection.execSQL("CREATE INDEX IF NOT EXISTS `index_stock_movements_date` ON `stock_movements` (`date`)")
        connection.execSQL("CREATE TABLE IF NOT EXISTS `sync_queue` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `tableName` TEXT NOT NULL, `recordId` TEXT NOT NULL, `operation` TEXT NOT NULL, `payload` TEXT NOT NULL, `createdAt` INTEGER NOT NULL)")
        connection.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)")
        connection.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'dc2f543aa6d0509d11f3ff3319d978d1')")
      }

      public override fun dropAllTables(connection: SQLiteConnection) {
        connection.execSQL("DROP TABLE IF EXISTS `businesses`")
        connection.execSQL("DROP TABLE IF EXISTS `categories`")
        connection.execSQL("DROP TABLE IF EXISTS `products`")
        connection.execSQL("DROP TABLE IF EXISTS `stock_movements`")
        connection.execSQL("DROP TABLE IF EXISTS `sync_queue`")
      }

      public override fun onCreate(connection: SQLiteConnection) {
      }

      public override fun onOpen(connection: SQLiteConnection) {
        connection.execSQL("PRAGMA foreign_keys = ON")
        internalInitInvalidationTracker(connection)
      }

      public override fun onPreMigrate(connection: SQLiteConnection) {
        dropFtsSyncTriggers(connection)
      }

      public override fun onPostMigrate(connection: SQLiteConnection) {
      }

      public override fun onValidateSchema(connection: SQLiteConnection):
          RoomOpenDelegate.ValidationResult {
        val _columnsBusinesses: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsBusinesses.put("id", TableInfo.Column("id", "TEXT", true, 1, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsBusinesses.put("name", TableInfo.Column("name", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsBusinesses.put("description", TableInfo.Column("description", "TEXT", false, 0,
            null, TableInfo.CREATED_FROM_ENTITY))
        _columnsBusinesses.put("currencySymbol", TableInfo.Column("currencySymbol", "TEXT", true, 0,
            null, TableInfo.CREATED_FROM_ENTITY))
        _columnsBusinesses.put("createdAt", TableInfo.Column("createdAt", "INTEGER", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsBusinesses.put("remoteId", TableInfo.Column("remoteId", "TEXT", false, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsBusinesses.put("syncedAt", TableInfo.Column("syncedAt", "INTEGER", false, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsBusinesses.put("pendingSync", TableInfo.Column("pendingSync", "INTEGER", true, 0,
            null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysBusinesses: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        val _indicesBusinesses: MutableSet<TableInfo.Index> = mutableSetOf()
        val _infoBusinesses: TableInfo = TableInfo("businesses", _columnsBusinesses,
            _foreignKeysBusinesses, _indicesBusinesses)
        val _existingBusinesses: TableInfo = read(connection, "businesses")
        if (!_infoBusinesses.equals(_existingBusinesses)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |businesses(com.example.inventoryappmultimod.core.database.local.entity.BusinessEntity).
              | Expected:
              |""".trimMargin() + _infoBusinesses + """
              |
              | Found:
              |""".trimMargin() + _existingBusinesses)
        }
        val _columnsCategories: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsCategories.put("id", TableInfo.Column("id", "TEXT", true, 1, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsCategories.put("businessId", TableInfo.Column("businessId", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsCategories.put("name", TableInfo.Column("name", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsCategories.put("createdAt", TableInfo.Column("createdAt", "INTEGER", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsCategories.put("remoteId", TableInfo.Column("remoteId", "TEXT", false, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsCategories.put("syncedAt", TableInfo.Column("syncedAt", "INTEGER", false, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsCategories.put("pendingSync", TableInfo.Column("pendingSync", "INTEGER", true, 0,
            null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysCategories: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        val _indicesCategories: MutableSet<TableInfo.Index> = mutableSetOf()
        _indicesCategories.add(TableInfo.Index("index_categories_businessId", false,
            listOf("businessId"), listOf("ASC")))
        val _infoCategories: TableInfo = TableInfo("categories", _columnsCategories,
            _foreignKeysCategories, _indicesCategories)
        val _existingCategories: TableInfo = read(connection, "categories")
        if (!_infoCategories.equals(_existingCategories)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |categories(com.example.inventoryappmultimod.core.database.local.entity.CategoryEntity).
              | Expected:
              |""".trimMargin() + _infoCategories + """
              |
              | Found:
              |""".trimMargin() + _existingCategories)
        }
        val _columnsProducts: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsProducts.put("id", TableInfo.Column("id", "TEXT", true, 1, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsProducts.put("businessId", TableInfo.Column("businessId", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsProducts.put("name", TableInfo.Column("name", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsProducts.put("description", TableInfo.Column("description", "TEXT", false, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsProducts.put("barcode", TableInfo.Column("barcode", "TEXT", false, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsProducts.put("categoryId", TableInfo.Column("categoryId", "TEXT", false, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsProducts.put("salePrice", TableInfo.Column("salePrice", "REAL", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsProducts.put("weightedAverageCost", TableInfo.Column("weightedAverageCost", "REAL",
            true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsProducts.put("currentStock", TableInfo.Column("currentStock", "REAL", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsProducts.put("minStockAlert", TableInfo.Column("minStockAlert", "REAL", true, 0,
            null, TableInfo.CREATED_FROM_ENTITY))
        _columnsProducts.put("photoUri", TableInfo.Column("photoUri", "TEXT", false, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsProducts.put("photoCropX", TableInfo.Column("photoCropX", "REAL", false, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsProducts.put("photoCropY", TableInfo.Column("photoCropY", "REAL", false, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsProducts.put("photoCropScale", TableInfo.Column("photoCropScale", "REAL", false, 0,
            null, TableInfo.CREATED_FROM_ENTITY))
        _columnsProducts.put("createdAt", TableInfo.Column("createdAt", "INTEGER", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsProducts.put("updatedAt", TableInfo.Column("updatedAt", "INTEGER", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsProducts.put("remoteId", TableInfo.Column("remoteId", "TEXT", false, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsProducts.put("syncedAt", TableInfo.Column("syncedAt", "INTEGER", false, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsProducts.put("pendingSync", TableInfo.Column("pendingSync", "INTEGER", true, 0,
            null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysProducts: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        _foreignKeysProducts.add(TableInfo.ForeignKey("categories", "SET NULL", "NO ACTION",
            listOf("categoryId"), listOf("id")))
        _foreignKeysProducts.add(TableInfo.ForeignKey("businesses", "CASCADE", "NO ACTION",
            listOf("businessId"), listOf("id")))
        val _indicesProducts: MutableSet<TableInfo.Index> = mutableSetOf()
        _indicesProducts.add(TableInfo.Index("index_products_businessId", false,
            listOf("businessId"), listOf("ASC")))
        _indicesProducts.add(TableInfo.Index("index_products_barcode", false, listOf("barcode"),
            listOf("ASC")))
        _indicesProducts.add(TableInfo.Index("index_products_categoryId", false,
            listOf("categoryId"), listOf("ASC")))
        val _infoProducts: TableInfo = TableInfo("products", _columnsProducts, _foreignKeysProducts,
            _indicesProducts)
        val _existingProducts: TableInfo = read(connection, "products")
        if (!_infoProducts.equals(_existingProducts)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |products(com.example.inventoryappmultimod.core.database.local.entity.ProductEntity).
              | Expected:
              |""".trimMargin() + _infoProducts + """
              |
              | Found:
              |""".trimMargin() + _existingProducts)
        }
        val _columnsStockMovements: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsStockMovements.put("id", TableInfo.Column("id", "TEXT", true, 1, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsStockMovements.put("businessId", TableInfo.Column("businessId", "TEXT", true, 0,
            null, TableInfo.CREATED_FROM_ENTITY))
        _columnsStockMovements.put("productId", TableInfo.Column("productId", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsStockMovements.put("type", TableInfo.Column("type", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsStockMovements.put("quantity", TableInfo.Column("quantity", "REAL", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsStockMovements.put("unitCostAtMoment", TableInfo.Column("unitCostAtMoment", "REAL",
            true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsStockMovements.put("unitSalePriceAtMoment",
            TableInfo.Column("unitSalePriceAtMoment", "REAL", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsStockMovements.put("totalProfit", TableInfo.Column("totalProfit", "REAL", true, 0,
            null, TableInfo.CREATED_FROM_ENTITY))
        _columnsStockMovements.put("date", TableInfo.Column("date", "INTEGER", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsStockMovements.put("note", TableInfo.Column("note", "TEXT", false, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsStockMovements.put("createdAt", TableInfo.Column("createdAt", "INTEGER", true, 0,
            null, TableInfo.CREATED_FROM_ENTITY))
        _columnsStockMovements.put("remoteId", TableInfo.Column("remoteId", "TEXT", false, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsStockMovements.put("syncedAt", TableInfo.Column("syncedAt", "INTEGER", false, 0,
            null, TableInfo.CREATED_FROM_ENTITY))
        _columnsStockMovements.put("pendingSync", TableInfo.Column("pendingSync", "INTEGER", true,
            0, null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysStockMovements: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        _foreignKeysStockMovements.add(TableInfo.ForeignKey("products", "CASCADE", "NO ACTION",
            listOf("productId"), listOf("id")))
        val _indicesStockMovements: MutableSet<TableInfo.Index> = mutableSetOf()
        _indicesStockMovements.add(TableInfo.Index("index_stock_movements_businessId", false,
            listOf("businessId"), listOf("ASC")))
        _indicesStockMovements.add(TableInfo.Index("index_stock_movements_productId", false,
            listOf("productId"), listOf("ASC")))
        _indicesStockMovements.add(TableInfo.Index("index_stock_movements_date", false,
            listOf("date"), listOf("ASC")))
        val _infoStockMovements: TableInfo = TableInfo("stock_movements", _columnsStockMovements,
            _foreignKeysStockMovements, _indicesStockMovements)
        val _existingStockMovements: TableInfo = read(connection, "stock_movements")
        if (!_infoStockMovements.equals(_existingStockMovements)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |stock_movements(com.example.inventoryappmultimod.core.database.local.entity.StockMovementEntity).
              | Expected:
              |""".trimMargin() + _infoStockMovements + """
              |
              | Found:
              |""".trimMargin() + _existingStockMovements)
        }
        val _columnsSyncQueue: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsSyncQueue.put("id", TableInfo.Column("id", "INTEGER", true, 1, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsSyncQueue.put("tableName", TableInfo.Column("tableName", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsSyncQueue.put("recordId", TableInfo.Column("recordId", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsSyncQueue.put("operation", TableInfo.Column("operation", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsSyncQueue.put("payload", TableInfo.Column("payload", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsSyncQueue.put("createdAt", TableInfo.Column("createdAt", "INTEGER", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysSyncQueue: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        val _indicesSyncQueue: MutableSet<TableInfo.Index> = mutableSetOf()
        val _infoSyncQueue: TableInfo = TableInfo("sync_queue", _columnsSyncQueue,
            _foreignKeysSyncQueue, _indicesSyncQueue)
        val _existingSyncQueue: TableInfo = read(connection, "sync_queue")
        if (!_infoSyncQueue.equals(_existingSyncQueue)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |sync_queue(com.example.inventoryappmultimod.core.database.local.entity.SyncQueueEntity).
              | Expected:
              |""".trimMargin() + _infoSyncQueue + """
              |
              | Found:
              |""".trimMargin() + _existingSyncQueue)
        }
        return RoomOpenDelegate.ValidationResult(true, null)
      }
    }
    return _openDelegate
  }

  protected override fun createInvalidationTracker(): InvalidationTracker {
    val _shadowTablesMap: MutableMap<String, String> = mutableMapOf()
    val _viewTables: MutableMap<String, Set<String>> = mutableMapOf()
    return InvalidationTracker(this, _shadowTablesMap, _viewTables, "businesses", "categories",
        "products", "stock_movements", "sync_queue")
  }

  public override fun clearAllTables() {
    super.performClear(true, "businesses", "categories", "products", "stock_movements",
        "sync_queue")
  }

  protected override fun getRequiredTypeConverterClasses(): Map<KClass<*>, List<KClass<*>>> {
    val _typeConvertersMap: MutableMap<KClass<*>, List<KClass<*>>> = mutableMapOf()
    _typeConvertersMap.put(BusinessDao::class, BusinessDao_Impl.getRequiredConverters())
    _typeConvertersMap.put(CategoryDao::class, CategoryDao_Impl.getRequiredConverters())
    _typeConvertersMap.put(ProductDao::class, ProductDao_Impl.getRequiredConverters())
    _typeConvertersMap.put(StockMovementDao::class, StockMovementDao_Impl.getRequiredConverters())
    _typeConvertersMap.put(SyncQueueDao::class, SyncQueueDao_Impl.getRequiredConverters())
    return _typeConvertersMap
  }

  public override fun getRequiredAutoMigrationSpecClasses(): Set<KClass<out AutoMigrationSpec>> {
    val _autoMigrationSpecsSet: MutableSet<KClass<out AutoMigrationSpec>> = mutableSetOf()
    return _autoMigrationSpecsSet
  }

  public override
      fun createAutoMigrations(autoMigrationSpecs: Map<KClass<out AutoMigrationSpec>, AutoMigrationSpec>):
      List<Migration> {
    val _autoMigrations: MutableList<Migration> = mutableListOf()
    return _autoMigrations
  }

  public override fun businessDao(): BusinessDao = _businessDao.value

  public override fun categoryDao(): CategoryDao = _categoryDao.value

  public override fun productDao(): ProductDao = _productDao.value

  public override fun stockMovementDao(): StockMovementDao = _stockMovementDao.value

  public override fun syncQueueDao(): SyncQueueDao = _syncQueueDao.value
}
