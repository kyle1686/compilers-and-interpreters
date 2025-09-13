# Excercise 6: Loops
# Takes a low bound, high bound, and step size from the user, then prints numbers incrementing by step amount continuously, starting from low and ending when the next number > high
# 
# @author Kyle Li
# @version 11/22/23
.data
	prompt: .asciiz "Enter a lower bound, an upper bound, and a step: "
	comma: .asciiz ", "
.text 0x00400000
.globl main
main:
	# print prompt
	la $a0, prompt
	li $v0, 4
	syscall

	# input and store low in a0
	li $v0, 5
	syscall
	move $a0, $v0
	
	# input and store high in t0
	li $v0, 5
	syscall
	move $t0, $v0
	
	# input and store step in t1
	li $v0, 5
	syscall
	move $t1, $v0
	
loop:
	# if the number > high, jump to finished to terminate program, else keep stepping
	bgt $a0, $t0, finished 
	
	# print
	li $v0, 1
	syscall
	
	 # add
	addu $a0, $a0, $t1
	
	# check again, so if its the end an extra comma won't be printed
	bgt $a0, $t0, finished 
	
	# store number elsewhere temporarily so comma can be printed
	move $t2, $a0 
	
	# print comma
	la $a0, comma
	li $v0, 4
	syscall
	
	# put number back in a0
	move $a0, $t2
	
	# loop back
	j loop

finished:
	# end
	li $v0, 10
	syscall
