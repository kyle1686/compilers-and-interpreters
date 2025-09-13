# Excercise 4: My own simple program
# Takes in a number from the user, multiplies it by two, and prints the result. 
# 
# @author Kyle Li
# @version 11/22/23
.text 0x00400000
.globl main
main:
	# input number
	li $v0, 5
	syscall
	
	# move to a0
	move $a0, $v0

	# multiply, keeping result in a0
	la $a1, 2
	mult $a1, $a0
	mflo $a0

	# print
	li $v0, 1
	syscall

	# normal termination
	li $v0, 10
	syscall
