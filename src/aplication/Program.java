package aplication;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

import entities.Product;
//import util.UpperCaseName;

public class Program {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		List<Product> list = new ArrayList<>();
		
		list.add(new Product("Tv", 900.00));
		list.add(new Product("Tablet", 1500.00));
		list.add(new Product("Celular", 2300.00));
		list.add(new Product("HD Case", 80.90));
		
		//List<String> names = list.stream().map(new UpperCaseName()).collect(Collectors.toList());
		
		List<String> names = list.stream().map(p -> p.getName().toUpperCase()).collect(Collectors.toList());

		
		System.out.println("LISTA ANTIGA");
		list.forEach(System.out::println);
		System.out.println("NOVA LISTA");
		names.forEach(System.out::println);
		
		
		
	}

	}


