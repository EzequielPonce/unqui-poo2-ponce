import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ar.edu.unq.po2.tp3.Counter;

class CounterTestCase {
		
		Counter contador; 
		ArrayList<Integer> listaPrueba = new ArrayList<>();
		

		@BeforeEach
		public void setUp() throws Exception {
			
			listaPrueba.add(1);
			listaPrueba.add(11);
			listaPrueba.add(100);
			listaPrueba.add(20);
			listaPrueba.add(2);
			
			contador = new Counter(listaPrueba);
			
			
		}
		
		@Test
		void testCantidadPares() {
			
			int cantidad = contador.contadorPares();
			
			assertEquals(cantidad, 3);
			//System.out.println("La cantidad de pares son " +cantidad );
		}
		
		@Test
		void testCantidadImpares() {
			
			int cantidad = contador.contadorImpares();
			
			assertEquals(cantidad, 2);
		}
		
		@Test
		void testCantidadMultiplos() {
			
			int cantidad = contador.contadorMultiplos(10);
			
			assertEquals(cantidad, 2);
		}

	}

