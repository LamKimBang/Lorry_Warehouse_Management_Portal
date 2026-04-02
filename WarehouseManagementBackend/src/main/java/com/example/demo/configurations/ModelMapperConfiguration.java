package com.example.demo.configurations;

import org.modelmapper.AbstractConverter;
import org.modelmapper.Converter;
import org.modelmapper.ModelMapper;
import org.modelmapper.PropertyMap;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.example.demo.dtos.CategoriesDTO;
import com.example.demo.dtos.CategoriesInsertDTO;
import com.example.demo.dtos.CompaniesDTO;
import com.example.demo.dtos.CompaniesInsertDTO;
import com.example.demo.dtos.GoodsIssueDTO;
import com.example.demo.dtos.GoodsIssueInsertDTO;
import com.example.demo.dtos.GoodsIssueItemDTO;
import com.example.demo.dtos.GoodsIssueItemInsertDTO;
import com.example.demo.dtos.GoodsReceiptDTO;
import com.example.demo.dtos.GoodsReceiptInsertDTO;
import com.example.demo.dtos.GoodsReceiptItemDTO;
import com.example.demo.dtos.GoodsReceiptItemInsertDTO;
import com.example.demo.dtos.InventoriesDTO;
import com.example.demo.dtos.InventoriesInsertDTO;
import com.example.demo.dtos.ProductsDTO;
import com.example.demo.dtos.ProductsInsertDTO;
import com.example.demo.dtos.UsersDTO;
import com.example.demo.dtos.WarehousesDTO;
import com.example.demo.dtos.WarehousesInsertDTO;
import com.example.demo.entities.Categories;
import com.example.demo.entities.Companies;
import com.example.demo.entities.GoodsIssueItems;
import com.example.demo.entities.GoodsIssues;
import com.example.demo.entities.GoodsReceiptItems;
import com.example.demo.entities.GoodsReceipts;
import com.example.demo.entities.Inventories;
import com.example.demo.entities.Products;
import com.example.demo.entities.Units;
import com.example.demo.entities.Users;
import com.example.demo.entities.Warehouses;

@Configuration
public class ModelMapperConfiguration {

	@Bean
	public ModelMapper modelMapper() {
		ModelMapper mapper = new ModelMapper();
		mapper.getConfiguration().setMatchingStrategy(MatchingStrategies.STRICT);

		Converter<Long, Companies> convertCompanyIdToCompany = new AbstractConverter<Long, Companies>() {

			@Override
			protected Companies convert(Long companyId) {
				if (companyId == null) return null;
				Companies company = new Companies();
				company.setId(companyId);
				return company;
			}
			
		};

		Converter<Long, Categories> convertCategoryIdToCategory = new AbstractConverter<Long, Categories>() {

			@Override
			protected Categories convert(Long categoryId) {
				if (categoryId == null) return null;
				Categories category = new Categories();
				category.setId(categoryId);
				return category;
			}
			
		};

		Converter<Long, Units> convertUnitIdToUnit = new AbstractConverter<Long, Units>() {

			@Override
			protected Units convert(Long unitId) {
				if (unitId == null) return null;
				Units unit = new Units();
				unit.setId(unitId);
				return unit;
			}
			
		};

		Converter<Long, Products> convertProductIdToProduct = new AbstractConverter<Long, Products>() {

			@Override
			protected Products convert(Long productId) {
				if (productId == null) return null;
				Products product = new Products();
				product.setId(productId);
				return product;
			}
			
		};

		Converter<Long, Warehouses> convertWarehouseIdToWarehouse = new AbstractConverter<Long, Warehouses>() {

			@Override
			protected Warehouses convert(Long warehouseId) {
				if (warehouseId == null) return null;
				Warehouses warehouse = new Warehouses();
				warehouse.setId(warehouseId);
				return warehouse;
			}
			
		};

		Converter<Long, Users> convertUserIdToUser = new AbstractConverter<Long, Users>() {

			@Override
			protected Users convert(Long userId) {
				if (userId == null) return null;
				Users user = new Users();
				user.setId(userId);
				return user;
			}
			
		};

		Converter<Long, GoodsIssues> convertGoodsIssueIdToGoodsIssue = new AbstractConverter<Long, GoodsIssues>() {

			@Override
			protected GoodsIssues convert(Long goodsIssueId) {
				if (goodsIssueId == null) return null;
				GoodsIssues goodsIssue = new GoodsIssues();
				goodsIssue.setId(goodsIssueId);
				return goodsIssue;
			}
			
		};

		Converter<Long, GoodsReceipts> convertGoodsReceiptIdToGoodsReceipt = new AbstractConverter<Long, GoodsReceipts>() {

			@Override
			protected GoodsReceipts convert(Long goodsReceiptId) {
				if (goodsReceiptId == null) return null;
				GoodsReceipts goodsReceipt = new GoodsReceipts();
				goodsReceipt.setId(goodsReceiptId);
				return goodsReceipt;
			}
			
		};
		
	    /* ================= Companies Mapper ================= */
		
		mapper.addMappings(new PropertyMap<CompaniesDTO, Companies>() {

			@Override
			protected void configure() {
				map().setId(source.getId());
				map().setCompanyName(source.getCompanyName());
				map().setCompanyCode(source.getCompanyCode());
				map().setAddress(source.getAddress());
				map().setPhone(source.getPhone());
				map().setStatus(source.getStatus());
				map().setTaxCode(source.getTaxCode());
			}
	
		});

		mapper.addMappings(new PropertyMap<CompaniesInsertDTO, Companies>() {

			@Override
			protected void configure() {
				map().setCompanyName(source.getCompanyName());
				map().setCompanyCode(source.getCompanyCode());
				map().setAddress(source.getAddress());
				map().setPhone(source.getPhone());
				map().setStatus(source.getStatus());
				map().setTaxCode(source.getTaxCode());
			}
	
		});

	    /* ================= Products Mapper ================= */
		
		mapper.addMappings(new PropertyMap<Products, ProductsDTO>() {

			@Override
			protected void configure() {
				map().setId(source.getId());
				map().setName(source.getName());
				map().setSku(source.getSku());
				map().setBarcode(source.getBarcode());
				map().setSalePrice(source.getSalePrice());
				map().setCostPrice(source.getCostPrice());
				map().setStatus(source.getStatus());
				map().setCompanyId(source.getCompanies().getId());
				map().setCompanyName(source.getCompanies().getCompanyName());
				map().setCategoryId(source.getCategories().getId());
				map().setCategoryName(source.getCategories().getName());
				map().setUnitId(source.getUnits().getId());
				map().setUnitName(source.getUnits().getUnitName());
			}
	
		});

		mapper.typeMap(ProductsInsertDTO.class, Products.class).addMappings(m -> {
			m.using(convertCompanyIdToCompany).map(ProductsInsertDTO::getCompanyId, Products::setCompanies);
			m.using(convertCategoryIdToCategory).map(ProductsInsertDTO::getCategoryId, Products::setCategories);
			m.using(convertUnitIdToUnit).map(ProductsInsertDTO::getUnitId, Products::setUnits);
		});

		mapper.addMappings(new PropertyMap<ProductsInsertDTO, Products>() {

			@Override
			protected void configure() {
				map().setName(source.getName());
				map().setSku(source.getSku());
				map().setBarcode(source.getBarcode());
				map().setSalePrice(source.getSalePrice());
				map().setCostPrice(source.getCostPrice());
				map().setStatus(source.getStatus());
			}
	
		});

		mapper.typeMap(ProductsDTO.class, Products.class).addMappings(m -> {
			m.using(convertCompanyIdToCompany).map(ProductsDTO::getCompanyId, Products::setCompanies);
			m.using(convertCategoryIdToCategory).map(ProductsDTO::getCategoryId, Products::setCategories);
			m.using(convertUnitIdToUnit).map(ProductsDTO::getUnitId, Products::setUnits);
		});

		mapper.addMappings(new PropertyMap<ProductsDTO, Products>() {

			@Override
			protected void configure() {
				map().setId(source.getId());
				map().setName(source.getName());
				map().setSku(source.getSku());
				map().setBarcode(source.getBarcode());
				map().setSalePrice(source.getSalePrice());
				map().setCostPrice(source.getCostPrice());
				map().setStatus(source.getStatus());
			}
	
		});

	    /* ================= Categories Mapper ================= */
		
		mapper.addMappings(new PropertyMap<Categories, CategoriesDTO>() {

			@Override
			protected void configure() {
				map().setId(source.getId());
				map().setCompanyId(source.getCompanies().getId());
				map().setCompanyName(source.getCompanies().getCompanyName());
				map().setName(source.getName());
				map().setParentId(source.getCategories().getId());
			}
	
		});
		
		mapper.typeMap(CategoriesInsertDTO.class, Categories.class).addMappings(m -> {
			m.using(convertCompanyIdToCompany).map(CategoriesInsertDTO::getCompanyId, Categories::setCompanies);
			m.using(convertCategoryIdToCategory).map(CategoriesInsertDTO::getParentId, Categories::setCategories);
		});

		mapper.addMappings(new PropertyMap<CategoriesInsertDTO, Categories>() {

			@Override
			protected void configure() {
				map().setName(source.getName());
			}
	
		});

		mapper.typeMap(CategoriesDTO.class, Categories.class).addMappings(m -> {
			m.using(convertCompanyIdToCompany).map(CategoriesDTO::getCompanyId, Categories::setCompanies);
			m.using(convertCategoryIdToCategory).map(CategoriesDTO::getParentId, Categories::setCategories);
		});

		mapper.addMappings(new PropertyMap<CategoriesDTO, Categories>() {

			@Override
			protected void configure() {
				map().setId(source.getId());
				map().setName(source.getName());
			}
	
		});

	    /* ================= Users Mapper ================= */

		mapper.addMappings(new PropertyMap<Users, UsersDTO>() {

			@Override
			protected void configure() {
				map().setId(source.getId());
				map().setCompanyId(source.getCompanies().getId());
				map().setCompanyName(source.getCompanies().getCompanyName());
				map().setUsername(source.getUsername());
				map().setPasswordHash(source.getPasswordHash());
				map().setRoleId(source.getRoles().getId());
				map().setRoleName(source.getRoles().getRoleName());
				map().setCreatedAt(source.getCreatedAt());
			}
	
		});

		/* ================= Good Issues Mapper ================= */
		
		mapper.addMappings(new PropertyMap<GoodsIssues, GoodsIssueDTO>() {

			@Override
			protected void configure() {
				map().setId(source.getId());
				map().setTruckId(source.getTrucks().getId());
				map().setTruckPlate(source.getTrucks().getLicensePlate());
				map().setWarehouseId(source.getWarehouses().getId());
				map().setWarehouseName(source.getWarehouses().getName());
				map().setWarehouseCode(source.getWarehouses().getCode());
				map().setCustomerId(source.getCustomers().getId());
				map().setCustomerName(source.getCustomers().getName());
				map().setCompanyId(source.getCompanies().getId());
				map().setCompanyName(source.getCompanies().getCompanyName());
				map().setIssueNumber(source.getIssueNo());
				map().setCreatedAt(source.getCreatedAt());
				map().setCreatedById(source.getUsers().getId());
				map().setCreatedByName(source.getUsers().getFullName());
			}
	
		});

		mapper.typeMap(GoodsIssueInsertDTO.class, GoodsIssues.class).addMappings(m -> {
			m.using(convertCompanyIdToCompany).map(GoodsIssueInsertDTO::getCompanyId, GoodsIssues::setCompanies);
			m.using(convertWarehouseIdToWarehouse).map(GoodsIssueInsertDTO::getWarehouseId, GoodsIssues::setWarehouses);
			m.using(convertUserIdToUser).map(GoodsIssueInsertDTO::getCreatedById, GoodsIssues::setUsers);
		});

		mapper.addMappings(new PropertyMap<GoodsIssueInsertDTO, GoodsIssues>() {

			@Override
			protected void configure() {
				map().setIssueNo(source.getIssueNumber());
				map().setCreatedAt(source.getCreatedAt());
			}
	
		});


		mapper.typeMap(GoodsIssueDTO.class, GoodsIssues.class).addMappings(m -> {
			m.using(convertCompanyIdToCompany).map(GoodsIssueDTO::getCompanyId, GoodsIssues::setCompanies);
			m.using(convertWarehouseIdToWarehouse).map(GoodsIssueDTO::getWarehouseId, GoodsIssues::setWarehouses);
			m.using(convertUserIdToUser).map(GoodsIssueDTO::getCreatedById, GoodsIssues::setUsers);
		});

		mapper.addMappings(new PropertyMap<GoodsIssueDTO, GoodsIssues>() {

			@Override
			protected void configure() {
				map().setId(source.getId());
				map().setIssueNo(source.getIssueNumber());
				map().setCreatedAt(source.getCreatedAt());
			}
	
		});

		/* ================= Good Issue Items Mapper ================= */
		
		mapper.addMappings(new PropertyMap<GoodsIssueItems, GoodsIssueItemDTO>() {

			@Override
			protected void configure() {
				map().setId(source.getId());
				map().setIssueId(source.getGoodsIssues().getId());
				map().setIssueNumber(source.getGoodsIssues().getIssueNo());
				map().setProductId(source.getProducts().getId());
				map().setProductSku(source.getProducts().getSku());
				map().setProductName(source.getProducts().getName());
				map().setQuantity(source.getQuantity());
				map().setUnitPrice(source.getUnitPrice());
				
			}
	
		});
		
		mapper.typeMap(GoodsIssueItemInsertDTO.class, GoodsIssueItems.class).addMappings(m -> {
			m.using(convertGoodsIssueIdToGoodsIssue).map(GoodsIssueItemInsertDTO::getIssueId, GoodsIssueItems::setGoodsIssues);
			m.using(convertProductIdToProduct).map(GoodsIssueItemInsertDTO::getProductId, GoodsIssueItems::setProducts);
		});

		mapper.addMappings(new PropertyMap<GoodsIssueItemInsertDTO, GoodsIssueItems>() {

			@Override
			protected void configure() {
				map().setQuantity(source.getQuantity());
				map().setUnitPrice(source.getUnitPrice());
				
			}
	
		});
		
		/* ================= Good Receipts Mapper ================= */
		mapper.addMappings(new PropertyMap<GoodsReceipts, GoodsReceiptDTO>() {

			@Override
			protected void configure() {
				map().setId(source.getId());
				map().setSupplierId(source.getSuppliers().getId());
				map().setSupplierName(source.getSuppliers().getName());
				map().setWarehouseId(source.getWarehouses().getId());
				map().setWarehouseName(source.getWarehouses().getName());
				map().setWarehouseCode(source.getWarehouses().getCode());
				map().setCompanyId(source.getCompanies().getId());
				map().setCompanyName(source.getCompanies().getCompanyName());
				map().setReceiptNumber(source.getReceiptNo());
				map().setCreatedAt(source.getCreatedAt());
				map().setCreatedById(source.getUsers().getId());
				map().setCreatedByName(source.getUsers().getFullName());
				
			}
	
		});

		mapper.typeMap(GoodsReceiptInsertDTO.class, GoodsReceipts.class).addMappings(m -> {
			m.using(convertCompanyIdToCompany).map(GoodsReceiptInsertDTO::getCompanyId, GoodsReceipts::setCompanies);
			m.using(convertWarehouseIdToWarehouse).map(GoodsReceiptInsertDTO::getWarehouseId, GoodsReceipts::setWarehouses);
			m.using(convertUserIdToUser).map(GoodsReceiptInsertDTO::getCreatedById, GoodsReceipts::setUsers);
		});

		mapper.addMappings(new PropertyMap<GoodsReceiptInsertDTO, GoodsReceipts>() {

			@Override
			protected void configure() {
				map().setReceiptNo(source.getReceiptNumber());
				map().setCreatedAt(source.getCreatedAt());
			}
	
		});

		mapper.typeMap(GoodsIssueDTO.class, GoodsIssues.class).addMappings(m -> {
			m.using(convertCompanyIdToCompany).map(GoodsIssueDTO::getCompanyId, GoodsIssues::setCompanies);
			m.using(convertWarehouseIdToWarehouse).map(GoodsIssueDTO::getWarehouseId, GoodsIssues::setWarehouses);
			m.using(convertUserIdToUser).map(GoodsIssueDTO::getCreatedById, GoodsIssues::setUsers);
		});

		mapper.addMappings(new PropertyMap<GoodsReceiptDTO, GoodsReceipts>() {

			@Override
			protected void configure() {
				map().setId(source.getId());
				map().setReceiptNo(source.getReceiptNumber());
				map().setCreatedAt(source.getCreatedAt());
			}
	
		});
		
		/* ================= Good Receipt Items Mapper ================= */
		mapper.addMappings(new PropertyMap<GoodsReceiptItems, GoodsReceiptItemDTO>() {

			@Override
			protected void configure() {
				map().setId(source.getId());
				map().setReceiptId(source.getGoodsReceipts().getId());
				map().setReceiptNumber(source.getGoodsReceipts().getReceiptNo());
				map().setProductId(source.getProducts().getId());
				map().setProductSku(source.getProducts().getSku());
				map().setProductName(source.getProducts().getName());
				map().setQuantity(source.getQuantity());
				map().setUnitPrice(source.getUnitPrice());
				
			}
	
		});

		
		mapper.typeMap(GoodsReceiptItemInsertDTO.class, GoodsReceiptItems.class).addMappings(m -> {
			m.using(convertGoodsReceiptIdToGoodsReceipt).map(GoodsReceiptItemInsertDTO::getReceiptId, GoodsReceiptItems::setGoodsReceipts);
			m.using(convertProductIdToProduct).map(GoodsReceiptItemInsertDTO::getProductId, GoodsReceiptItems::setProducts);
		});

		mapper.addMappings(new PropertyMap<GoodsReceiptItemInsertDTO, GoodsReceiptItems>() {

			@Override
			protected void configure() {
				map().setQuantity(source.getQuantity());
				map().setUnitPrice(source.getUnitPrice());
				
			}
	
		});
		
		/* ================= Inventory Mapper ================= */

		mapper.addMappings(new PropertyMap<Inventories, InventoriesDTO>() {

			@Override
			protected void configure() {
				map().setId(source.getId());
				map().setQuantity(source.getQuantity());
				map().setLastUpdated(source.getLastUpdated());
				map().setCompanyId(source.getCompanies().getId());
				map().setCompanyName(source.getCompanies().getCompanyName());
				map().setProductId(source.getProducts().getId());
				map().setProductName(source.getProducts().getName());
				map().setWarehouseId(source.getWarehouses().getId());
				map().setWarehouseName(source.getWarehouses().getName());
				
			}
	
		});

		mapper.typeMap(InventoriesInsertDTO.class, Inventories.class).addMappings(m -> {
			m.using(convertCompanyIdToCompany).map(InventoriesInsertDTO::getCompanyId, Inventories::setCompanies);
			m.using(convertProductIdToProduct).map(InventoriesInsertDTO::getProductId, Inventories::setProducts);
			m.using(convertWarehouseIdToWarehouse).map(InventoriesInsertDTO::getWarehouseId, Inventories::setWarehouses);
		});

		mapper.addMappings(new PropertyMap<InventoriesInsertDTO, Inventories>() {

			@Override
			protected void configure() {
				map().setQuantity(source.getQuantity());
				map().setLastUpdated(source.getLastUpdated());
			}
	
		});

		mapper.typeMap(InventoriesDTO.class, Inventories.class).addMappings(m -> {
			m.using(convertCompanyIdToCompany).map(InventoriesDTO::getCompanyId, Inventories::setCompanies);
			m.using(convertProductIdToProduct).map(InventoriesDTO::getProductId, Inventories::setProducts);
			m.using(convertWarehouseIdToWarehouse).map(InventoriesDTO::getWarehouseId, Inventories::setWarehouses);
		});

		mapper.addMappings(new PropertyMap<InventoriesDTO, Inventories>() {

			@Override
			protected void configure() {
				map().setId(source.getId());
				map().setQuantity(source.getQuantity());
				map().setLastUpdated(source.getLastUpdated());
			}
	
		});
		
		/* ================= Warehouse Mapper ================= */

		mapper.addMappings(new PropertyMap<Warehouses, WarehousesDTO>() {

			@Override
			protected void configure() {
				map().setId(source.getId());
				map().setName(source.getName());
				map().setCode(source.getCode());
				map().setAddress(source.getAddress());
				map().setStatus(source.getStatus());
				map().setCompanyId(source.getCompanies().getId());
				map().setCompanyName(source.getCompanies().getCompanyName());
				
			}
	
		});

		mapper.typeMap(WarehousesInsertDTO.class, Warehouses.class).addMappings(m -> {
			m.using(convertCompanyIdToCompany).map(WarehousesInsertDTO::getCompanyId, Warehouses::setCompanies);
		});

		mapper.addMappings(new PropertyMap<WarehousesInsertDTO, Warehouses>() {

			@Override
			protected void configure() {
				map().setName(source.getName());
				map().setCode(source.getCode());
				map().setAddress(source.getAddress());
				map().setStatus(source.getStatus());
				
			}
	
		});

		mapper.typeMap(WarehousesDTO.class, Warehouses.class).addMappings(m -> {
			m.using(convertCompanyIdToCompany).map(WarehousesDTO::getCompanyId, Warehouses::setCompanies);
		});

		mapper.addMappings(new PropertyMap<WarehousesDTO, Warehouses>() {

			@Override
			protected void configure() {
				map().setId(source.getId());
				map().setName(source.getName());
				map().setCode(source.getCode());
				map().setAddress(source.getAddress());
				map().setStatus(source.getStatus());
				
			}
	
		});
		
		/* ================= DIVIDER ================= */
		
		return mapper;
	}

}
