package com;

import java.util.concurrent.CompletableFuture;

public class _1 {
	public static void main(String args[]) {
		
	CompletableFuture<String> cookies = CompletableFuture.supplyAsync(() -> {
	    try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	    return "Cookies ready!";
	});

	CompletableFuture<String> laundry = CompletableFuture.supplyAsync(() -> {
	    try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	    return "Laundry done!";
	});

	CompletableFuture<Void> all = CompletableFuture.allOf(cookies, laundry);
	all.join();

	System.out.println(cookies.join());
	System.out.println(laundry.join());

	}
}
