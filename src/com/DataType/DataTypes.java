package com.DataType;

public class DataTypes {

	public String getDatatype(String datatype) {
		return datatype;

	}

	public static void main(String args[]) {
		DataTypes dt = new DataTypes();
		String str = dt.getDatatype("Premitives");
		System.out.println("DataType is"+" "+ str);
		byte b = 2;
		short s = 22;
		int i = 256;
		float f = 3;
		double d = 9.6;
		// boolean bo=
		char c = 'k';

	}

}
