# Array
# Takes 10 numbers from the user and stores them in an array. Prints the sum, min, and max of the numbers. 
# 
# @author Kyle Li
# @version 11/22/23
.data
	prompt: .asciiz "Enter 10 numbers: "
	array: .space 40
	sum: .asciiz "\nsum: "
	min: .asciiz "\nmin: "
	max: .asciiz "\nmax: "
.text 0x00400000
.globl main
main:
	# print prompt
	la $a0, prompt
	li $v0, 4
	syscall
	
	# take the first number so max and min can be properly defined
	li $v0, 5
	syscall
	
	# sum
	move $t0, $v0
	# max
	move $t1, $v0
	# min
	move $t2, $v0
	
	# index
	li $t3, 0
	
	# store first element in 0th index
	sb $v0, array($t3)
	
	# add one to index
	addu $t3, $t3, 1
	
takeinput:
	# while the index is less than 10, keep inputting
	bgt $t3, 9, end

	# input next number
	li $v0, 5
	syscall
	
	# put number in array at the index
	sb $v0, array($t3)
	
	# increment index
	addu $t3, $t3, 1
	
	# add the current number to the sum
	addu $t0, $t0, $v0
	
	# if the number is more/less than the current max/min, update the max/min to the new number
	bgt $v0, $t1, setmax
	blt $v0, $t2, setmin
	
	# loop again
	j takeinput
	
setmax: 
	# updates the max 
	move $t1, $v0
	j takeinput
	
setmin: 
	# updates the min
	move $t2, $v0
	j takeinput
	
end:
	# prints sum 
	la $a0, sum
	li $v0, 4
	syscall
	move $a0, $t0
	li $v0, 1
	syscall	
	
	# prints max
	la $a0, max
	li $v0, 4
	syscall
	move $a0, $t1
	li $v0, 1
	syscall	
	
	# prints min
	la $a0, min
	li $v0, 4
	syscall
	move $a0, $t2
	li $v0, 1
	syscall	
	
	li $v0, 10
	syscall
	

	
