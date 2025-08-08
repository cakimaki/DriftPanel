package org.example.Old;

import com.sun.jna.Pointer;
import com.sun.jna.platform.win32.Kernel32;
import com.sun.jna.platform.win32.WinBase;
import com.sun.jna.platform.win32.WinNT;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public class AcPhysicsReaderOld {
	
	private static final String PHYSICS_BLOCK = "Local\\acpmf_physics";
	private static final int FILE_MAP_READ = WinNT.SECTION_MAP_READ; // 0x0004
	private static final int PHYSICS_SIZE = 2048; // big enough to hold all physics data
	
	public static void main(String[] args) throws InterruptedException {
		// Try to open the shared memory
		WinNT.HANDLE hMap = Kernel32.INSTANCE.OpenFileMapping(FILE_MAP_READ, false, PHYSICS_BLOCK);
		if (hMap == null || WinBase.INVALID_HANDLE_VALUE.equals(hMap)) {
			System.err.println("Could not open shared memory block: " + PHYSICS_BLOCK);
			return;
		}
		
		// Map a view of the file into our process
		Pointer baseAddress = Kernel32.INSTANCE.MapViewOfFile(hMap, FILE_MAP_READ, 0, 0, PHYSICS_SIZE);
		if (baseAddress == null) {
			System.err.println("Could not map view of file.");
			Kernel32.INSTANCE.CloseHandle(hMap);
			return;
		}
		
		System.out.println("Connected to Assetto Corsa physics data. Press Ctrl+C to exit.");
		
		while (true) {
			byte[] data = baseAddress.getByteArray(0, PHYSICS_SIZE);
			ByteBuffer bb = ByteBuffer.wrap(data).order(ByteOrder.LITTLE_ENDIAN);
			
			// The first few floats in physics struct:
			// [0] speedKmh, [1] gas, [2] brake, [3] steer, [4] gear, [5] rpm
			float speedKmh = bb.getFloat(0);
			float gas = bb.getFloat(4);
			float brake = bb.getFloat(8);
			float steer = bb.getFloat(12);
			int gear = bb.getInt(16); // gear is int in AC physics struct
			float rpm = bb.getFloat(20);
			
			System.out.printf("Speed: %.1f km/h\nw | Throttle: %.2f | Brake: %.2f \n| Steer: %.2f | Gear: %d \n| RPM: %.0f%n",
					speedKmh, gas, brake, steer, gear, rpm);
			
			Thread.sleep(1000);
		}
		
		// (Not reached in this loop, but good practice:)
		// Kernel32.INSTANCE.UnmapViewOfFile(baseAddress);
		// Kernel32.INSTANCE.CloseHandle(hMap);
	}
}
