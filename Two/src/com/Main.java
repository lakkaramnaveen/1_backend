package com;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

public class Main {

	public static void main(String[] args) throws InterruptedException, ExecutionException {
		// TODO Auto-generated method stub
		
		Main m = new Main();
		CompletableFuture<String> c1 = m.task1();
		CompletableFuture<String> c2 = m.task2();
		
		CompletableFuture<String> combinedFuture = c1.thenCombine(c2, (result1, result2) -> {
            return "Combined Result: " + result1 + " and " + result2;
        });

        // Get the final combined result
        String finalResult = combinedFuture.get();
        System.out.println(finalResult);

	}
	
	public CompletableFuture<String> task1(){
		return CompletableFuture.supplyAsync(() -> {
			try {
				Thread.sleep(1000);
			}catch(InterruptedException e) {
				Thread.currentThread().interrupt();
			}
			return "Task 1";
		});
	}
	
	public CompletableFuture<String> task2(){
		return CompletableFuture.supplyAsync(() -> {
			try {
				Thread.sleep(1500);
			}catch(InterruptedException e) {
				Thread.currentThread().interrupt();
			}
			return "Task 2";
		});
	}

}