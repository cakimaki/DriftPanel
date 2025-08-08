package org.example.model;

public class PhysicsData {
	private float gas;
	private float brake;
	private int gear;
	private int rpms;
	private float steerAngle;
	private float speedKmh;
	private float velocityX;
	private float velocityY;
	private float velocityZ;
	private float heading;
	private float pitch;
	private float roll;
	private float clutch;
	
	/*
	Position of the data:
	velocityZ - 40
	heading - 208
	pitch - 212
	roll - 216
	clutch - 364
	* */
	public PhysicsData() {
	}
	
	public PhysicsData(float gas, float brake, int gear, int rpms, float steerAngle, float speedKmh, float velocityX, float velocityY, float velocityZ, float heading, float pitch, float roll, float clutch){
		this.gas = gas;
		this.brake = brake;
		this.gear = gear;
		this.rpms = rpms;
		this.steerAngle = steerAngle;
		this.speedKmh = speedKmh;
		this.velocityX = velocityX;
		this.velocityY = velocityY;
		this.velocityZ = velocityZ;
		this.heading = heading;
		this.pitch = pitch;
		this.roll = roll;
		this.clutch = clutch;
	}
	
	@Override
	public String toString() {
		return "PhysicsData{" +
				"gas=" + gas +
				", brake=" + brake +
				", gear=" + gear +
				", rpms=" + rpms +
				", steerAngle=" + steerAngle +
				", speedKmh=" + speedKmh +
				", velocityX=" + velocityX +
				", velocityY=" + velocityY +
				", velocityZ=" + velocityZ +
				", heading=" + heading +
				", pitch=" + pitch +
				", roll=" + roll +
				", clutch=" + clutch +
				'}';
	}
	
	public float getGas(){
		return this.gas;
	}
	public float getBrake(){
		return this.brake;
	}
	public int getGear(){
		return this.gear;
	}
	public int getRpms(){
		return this.rpms;
	}
	public float getSteerAngle(){
		return this.steerAngle;
	}
	public float getSpeedKmh(){
		return this.speedKmh;
	}
	public float getVelocityX(){
		return this.velocityX;
	}
	public float getVelocityY(){
		return this.velocityY;
	}
	public float getVelocityZ(){
		return this.velocityZ;
	}
	public float getHeading(){
		return this.heading;
	}
	public float getPitch(){
		return this.pitch;
	}
	public float getRoll(){
		return this.roll;
	}
	public float getClutch(){
		return this.clutch;
	}

}
