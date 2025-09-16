package com.vcube.jdbc;

public class Product1 {

	public static void main(String[] args) {
		DBoperations01 db = new DBoperations01();
	   PojoDemo1 pj = new PojoDemo1();
//		pj.setPid(11);
//		pj.setPname("Sharpner");
//		pj.setPrice(200);
//		db.insertProduct(pj);





		
	//	db.insertProduct(106, "Whitener", 180);
		db.updateProduct(100,"Whitener");

	//	db.deleteProduct(3);
		//db.selectAllProduct();



		

	}

}
