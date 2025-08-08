package org.example.Old;

import com.sun.jna.Pointer;
import com.sun.jna.platform.win32.Kernel32;
import com.sun.jna.platform.win32.WinBase;
import com.sun.jna.platform.win32.WinNT;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public class AcPhysicsReaderNew {
	
	private static final int FILE_MAP_READ = WinNT.SECTION_MAP_READ; // 0x0004
	
	private static final int STATIC_INFO_SIZE = 1344;
	private static final int GRAPHICS_SIZE = 1488;
	private static final int PHYSICS_SIZE = 2048; // safe size
	
	private static final String STATIC_INFO_NAME  = "Local\\acpmf_static";
	private static final String PHYSICS_NAME = "Local\\acpmf_physics";
	private static final String GRAPHICS_NAME = "Local\\acpmf_graphics";
	public static void main(String[] args) throws InterruptedException {
		WinNT.HANDLE hMap = Kernel32.INSTANCE.OpenFileMapping(FILE_MAP_READ, false, PHYSICS_NAME);
		if (hMap == null || WinBase.INVALID_HANDLE_VALUE.equals(hMap)) {
			System.err.println("Could not open shared memory: " + PHYSICS_NAME);
			return;
		}
		
		Pointer baseAddress = Kernel32.INSTANCE.MapViewOfFile(hMap, FILE_MAP_READ, 0, 0, PHYSICS_SIZE);
		if (baseAddress == null) {
			System.err.println("Could not map view of file.");
			Kernel32.INSTANCE.CloseHandle(hMap);
			return;
		}
		
		System.out.println("Connected to AC physics. Press Ctrl+C to exit.");

//		while (true) {
//			byte[] data = baseAddress.getByteArray(0, PHYSICS_SIZE);
//			ByteBuffer bb = ByteBuffer.wrap(data).order(ByteOrder.LITTLE_ENDIAN);
//
//			float speedKmh = bb.getFloat(0);
//			float gas = bb.getFloat(4);
//			float brake = bb.getFloat(8);
//			float steer = bb.getFloat(12);
//			int gear = bb.getInt(16);
//			float rpm = bb.getFloat(20);
//
//			// Position (x,y,z) at offset 76
//			float posX = bb.getFloat(76);
//			float posY = bb.getFloat(80);
//			float posZ = bb.getFloat(84);
//
//			// Orientation (pitch, yaw, roll) at offset 112
//			float pitch = bb.getFloat(112);
//			float yaw = bb.getFloat(116);
//			float roll = bb.getFloat(120);
//			System.out.println(data);
////			System.out.printf(
////					"Speed: %.1f km/h | Throttle: %.2f | Brake: %.2f | Gear: %d | RPM: %.0f%n",
////					speedKmh, gas, brake, gear, rpm
////			);
////
////			System.out.printf(
////					"Pos: [%.2f, %.2f, %.2f] | Yaw: %.2f° | Pitch: %.2f° | Roll: %.2f°%n",
////					posX, posY, posZ,
////					Math.toDegrees(yaw),
////					Math.toDegrees(pitch),
////					Math.toDegrees(roll)
////			);
////
////			System.out.printf(
////					"Raw Data [offset 0..24]: speed=%.2f, gas=%.2f, brake=%.2f, steer=%.2f, gear=%d, rpm=%.2f%n",
////					bb.getFloat(0),    // speedKmh
////					bb.getFloat(4),    // gas
////					bb.getFloat(8),    // brake
////					bb.getFloat(12),   // steer
////					bb.getInt(16),     // gear
////					bb.getFloat(20)    // rpm
////			);
////
//
		//todo
		while (true) {
			byte[] data = baseAddress.getByteArray(0, PHYSICS_SIZE); // 2048 bytes
			ByteBuffer bb = ByteBuffer.wrap(data).order(ByteOrder.LITTLE_ENDIAN);
			float throttle = bb.getFloat(4);
			float brake = bb.getFloat(8);
			int gear = bb.getInt(16);
			int rpm = bb.getInt(20);
			float steering = bb.getFloat(24);
			float speedMps = bb.getFloat(28);
			float speedKmh = speedMps * 3.6f;
			
			float posX = bb.getFloat(76);
			float posY = bb.getFloat(80);
			float posZ = bb.getFloat(84);
			
			float pitch = bb.getFloat(112);
			float yaw = bb.getFloat(116);
			float roll = bb.getFloat(120);
			
			
			System.out.printf("\rposX : " + posX + " posY : " + posY + " posZ: " + posZ + " pitch : " + pitch + " yaw : " + yaw + " roll: " + roll);
			
			
			Thread.sleep(100);
		}
		
		
		//float[] prevValues = new float[PHYSICS_SIZE / 4];

// Initialize prevValues once before loop
//		byte[] initialData = baseAddress.getByteArray(0, PHYSICS_SIZE);
//		ByteBuffer initialBb = ByteBuffer.wrap(initialData).order(ByteOrder.LITTLE_ENDIAN);
//		for (int i = 0; i < PHYSICS_SIZE; i += 4) {
//			prevValues[i/4] = initialBb.getFloat(i);
//		}
//
//		while (true) {
//			byte[] data = baseAddress.getByteArray(0, PHYSICS_SIZE);
//			ByteBuffer bb = ByteBuffer.wrap(data).order(ByteOrder.LITTLE_ENDIAN);
//
//			StringBuilder line = new StringBuilder("\r");
//			boolean hasChanges = false;
//
//			for (int i = 0; i < PHYSICS_SIZE; i += 4) {
//				float val = bb.getFloat(i);
//				if (i == 116 || i == 120 || i == 76 || i == 80 || i == 72 || i == 84 || i == 112 || i == 4 || i == 276) {
//					continue;
//				}
//				if (val != prevValues[i / 4]) {
//					line.append(String.format("Offset %3d: %.3f -> %.3f  ", i, prevValues[i / 4], val));
//					prevValues[i / 4] = val;
//					hasChanges = true;
//				}
//			}
//
//			if (!hasChanges) {
//				line.append("No changes detected...                   ");
//			} else {
//				while (line.length() < 100) line.append(' ');
//			}
//
//			System.out.print(line.toString());
//			Thread.sleep(200);
//		}
//
//
	
		
	}
}


//todo
// old main use just in case...
/*package org.example;

import com.sun.jna.Pointer;
import com.sun.jna.platform.win32.Kernel32;
import com.sun.jna.platform.win32.WinBase;
import com.sun.jna.platform.win32.WinNT;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;


public class Main {
	private static final int FILE_MAP_READ = WinNT.SECTION_MAP_READ; // 0x0004
	
	private static final int STATIC_INFO_SIZE = 1344;
	private static final int GRAPHICS_SIZE = 1488;
	private static final int PHYSICS_SIZE = 2048; // safe size
	
	private static final String STATIC_INFO_NAME = "Local\\acpmf_static";
	private static final String PHYSICS_NAME = "Local\\acpmf_physics";
	private static final String GRAPHICS_NAME = "Local\\acpmf_graphics";
	
	public static void main(String[] args) throws InterruptedException {
		WinNT.HANDLE hMap = Kernel32.INSTANCE.OpenFileMapping(FILE_MAP_READ, false, PHYSICS_NAME);
		if (hMap == null || WinBase.INVALID_HANDLE_VALUE.equals(hMap)) {
			System.err.println("Could not open shared memory: " + PHYSICS_NAME);
			return;
		}
		
		Pointer baseAddress = Kernel32.INSTANCE.MapViewOfFile(hMap, FILE_MAP_READ, 0, 0, PHYSICS_SIZE);
		if (baseAddress == null) {
			System.err.println("Could not map view of file.");
			Kernel32.INSTANCE.CloseHandle(hMap);
			return;
		}
		
		System.out.println("Connected to AC physics. Press Ctrl+C to exit.");

		//todo
		while (true) {
			byte[] data = baseAddress.getByteArray(0, PHYSICS_SIZE); // 2048 bytes
			ByteBuffer bb = ByteBuffer.wrap(data).order(ByteOrder.LITTLE_ENDIAN);
			float throttle = bb.getFloat(4);
			float brake = bb.getFloat(8);
			int gear = bb.getInt(16);
			
			int rpm = bb.getInt(20);
			float steering = bb.getFloat(24);
			float speedMps = bb.getFloat(28);
			float speedKmh = speedMps * 3.6f;
			
			float posX = bb.getFloat(76);
			float posY = bb.getFloat(80);
			float posZ = bb.getFloat(84);
			
			float pitch = bb.getFloat(112);
			float yaw = bb.getFloat(116);
			float roll = bb.getFloat(120);
			
			
			System.out.printf("\rposX : " + throttle + " posY : " + posY + " posZ: " + posZ + " pitch : " + pitch + " yaw : " + yaw + " roll: " + roll);
			
			
			Thread.sleep(100);
		}
		
	}
	
}*/