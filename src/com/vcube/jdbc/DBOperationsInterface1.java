package com.vcube.jdbc;

public interface DBOperationsInterface1 {
	void insertProduct(PojoDemo1 pj );


	void updateProduct(int price, String pname);
	//void updateProduct();
	

	void deleteProduct(int pid);
	
	void selectAllProduct();

}
