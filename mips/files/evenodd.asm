# Excercise 5: Conditionals
# Takes in a number from the user and checks to see if it is even or odd, printing the result it finds
# 
# @author Kyle Li
# @version 11/22/23
.data
	even: .asciiz "Even"
	odd: .asciiz "Odd"
	prompt: .asciiz "Enter a number: "
.text 0x00400000
.globl main
main:
	# print prompt
	la $a0, prompt
	li $v0, 4
	syscall

	# input number
	li $v0, 5
	syscall
	
	move $a0, $v0
	
	# divide by 2 and store remainder in a0
	la $a1, 2
	div $a0, $a1
	mfhi $a0
	
	# if remainder is 1, jump to isOdd label (number is odd), else continue executing (number is even)
	bgt $a0, 0, isOdd
	
	# print even 
	la $a0, even
	li $v0, 4
	syscall
	
	li $v0, 10
	syscall
isOdd:
	# print odd
	la $a0, odd
	li $v0, 4
	syscall
	
	li $v0, 10
	syscall
	
