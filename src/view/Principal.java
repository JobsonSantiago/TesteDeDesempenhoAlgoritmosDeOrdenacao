package view;
import br.edu.fateczl.bubblesort.*;
import br.edu.fateczl.mergesort.*;
import br.edu.fateczl.quicksort.*;

public class Principal {

	public static void main(String[] args) {
		int tamanho = 1500;
		
		int [] vet1 = new int[tamanho];
		int [] vet2 = new int[tamanho];
		int [] vet3 = new int[tamanho];
		
		
		for(int i = 0; i<tamanho; i++) {
			vet1[i] = (int) (Math.random() * 101);
			vet2[i] = vet1[i];
			vet3[i] = vet1[i];
		}
		
		QuickSort qs = new QuickSort();
		BubbleSort bs = new BubbleSort();
		MergeSort ms = new MergeSort();
		
		double tempoInicio = System.nanoTime();
		qs.quickSort(vet1, 0, tamanho-1);
		double tempoFinal = System.nanoTime();
		double tempoTotal = tempoFinal - tempoInicio;
		tempoTotal = tempoTotal / Math.pow(10, 9);
		System.out.println("Quick: "+tempoTotal);
		
		tempoInicio = System.nanoTime();
		ms.mergeSort(vet2, 0, tamanho-1);
		tempoFinal = System.nanoTime();
		tempoTotal = tempoFinal - tempoInicio;
		tempoTotal = tempoTotal / Math.pow(10, 9);
		System.out.println("Merge: "+tempoTotal);
		
		tempoInicio = System.nanoTime();
		bs.bubbleSort(vet3, tamanho);
		tempoFinal = System.nanoTime();
		tempoTotal = tempoFinal - tempoInicio;
		tempoTotal = tempoTotal / Math.pow(10, 9);
		System.out.println("Bubble: "+tempoTotal);
			
	}

}
