package view;

import java.text.DecimalFormat;

import br.edu.fateczl.ordenacao.*;

public class TesteDesempenho {

	public static void main(String[] args) {
		QuickSort qSort = new QuickSort();
		MergeSort mSort = new MergeSort();
		BubbleSort bSort = new BubbleSort();
		DecimalFormat df = new DecimalFormat("0.000000000");		
		
		
		int[] vetor = new int[1500];
		int tamanho = vetor.length;
		
		for(int i = 0; i < tamanho; i++) {
			vetor[tamanho-i-1] = i;
		}
		
		int[] bVet = new int[1500];
		for(int i = 0; i < tamanho; i++) {
			bVet[tamanho-i-1] = i;
		}
		
		
		
		double tempoI = System.nanoTime();
		bSort.bbSort(bVet);
		double tempoF = System.nanoTime();
		double tempoTotalB = (tempoF - tempoI) / Math.pow(10, 9);
		System.out.println("BubbleSort ==> " + tempoTotalB);
		
		tempoI = System.nanoTime();
		int[] mVet = mSort.mgSort(vetor, 0, tamanho-1);
		tempoF = System.nanoTime();
		double tempoTotalM  = (tempoF - tempoI) / Math.pow(10, 9);
		System.out.println("MergeSort ==> " + tempoTotalM);
		
		
		tempoI = System.nanoTime();
		int[] qVet = qSort.quickSort(vetor, 0, tamanho-1);
		tempoF = System.nanoTime();
		double tempoTotalQ = (tempoF - tempoI) / Math.pow(10, 9);
		System.out.println("QuickSort ==> " + tempoTotalM);
		
		
		
	}
	

}
