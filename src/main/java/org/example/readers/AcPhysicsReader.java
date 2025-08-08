package org.example.readers;

import com.sun.jna.Pointer;
import com.sun.jna.platform.win32.Kernel32;
import com.sun.jna.platform.win32.WinBase;
import com.sun.jna.platform.win32.WinNT;
import org.example.model.PhysicsData;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;


public class AcPhysicsReader {
	private static final int FILE_MAP_READ = WinNT.SECTION_MAP_READ; // 0x0004
	private static final int PHYSICS_SIZE = 2048; // safe size
	private static final String PHYSICS_NAME = "Local\\acpmf_physics";
	
	private Pointer baseAddress;
	
	public AcPhysicsReader(){
		this.baseAddress = initializeSharedMemory();
	}
	
	private Pointer initializeSharedMemory(){
		WinNT.HANDLE hMap = Kernel32.INSTANCE.OpenFileMapping(FILE_MAP_READ, false, PHYSICS_NAME);
		if (hMap == null || WinBase.INVALID_HANDLE_VALUE.equals(hMap)) {
			System.err.println("Could not open shared memory: " + PHYSICS_NAME);
			return null;
		}
		
		Pointer baseAddress = Kernel32.INSTANCE.MapViewOfFile(hMap, FILE_MAP_READ, 0, 0, PHYSICS_SIZE);
		if (baseAddress == null) {
			System.err.println("Could not map view of file.");
			Kernel32.INSTANCE.CloseHandle(hMap);
			return null;
		}
		
		return baseAddress;
	}
	
	public boolean isConnected(){
		return baseAddress != null;
	}
	
	public PhysicsData readData(){
			if(!isConnected()){
				return null;
			}
			
			// get the byte array from memory and insert it into ByteBuffer
			byte[] data = baseAddress.getByteArray(0,PHYSICS_SIZE);
			//byte buffer so we can extract and convert the bytes into the data types. (little endian is the sequence that Assetto Corsa orders the bytes)
			ByteBuffer bb = ByteBuffer.wrap(data).order(ByteOrder.LITTLE_ENDIAN);
			
			float throttle = bb.getFloat(4);
			float brake = bb.getFloat(8);
			int gear = bb.getInt(16);
			int rpms = bb.getInt(20);
			float steerAngle = bb.getFloat(24);
			float speedKmh = bb.getFloat(28);
			float velocityX = bb.getFloat(32);
			float velocityY = bb.getFloat(36);
			float velocityZ = bb.getFloat(40);
			float heading = bb.getFloat(208);
			float pitch = bb.getFloat(212);
			float roll = bb.getFloat(216);
			float clutch = bb.getFloat(364);
			//float heading, float pitch, float roll, float clutch){
			
			return new PhysicsData(throttle, brake, gear, rpms, steerAngle,speedKmh, velocityX, velocityY,velocityZ, heading, pitch, roll, clutch);
	}
	
}
