# This program prompts the user to enter two numbers in the range
# [1000 - 5000] inclusive. Once the user enters the two values successfully
# it prints the sum of the two numbers
#
# @author	Kyle, Anya
# @version 	10/17/23
	
	
	.data

msg: 	.asciiz		"Enter a number between 1000 and 5000\n"
err:	.asciiz		"Reenter the numbers within the range. try again\n"

	.text

	.globl main

main:

	#Your code goes here bvc
	la $a0, msg
	li $v0, 4
	syscall
	
	li $v0, 5 # input first number
	syscall
	
	blt $v0, 1000, bad # if a0 less than 1000
	bgt $v0, 5000, bad # if a0 greater than 5000
	
	move $a1, $v0
	
	li $v0, 5 # input second number
	syscall
	
	blt $v0, 1000, bad # if a0 less than 1000
	bgt $v0, 5000, bad  # if a0 greater than 5000

	
	addu $a0, $a1, $v0
	
	li $v0, 1
	syscall
	li $v0, 10
	syscall

bad:
	la $a0, err
	li $v0, 4
	syscall
	j main
	
	

	

 