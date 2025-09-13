# Prompts the user for their name then print's Hello user name
# 
# @author Kyle, Anya
# @version 11/17

	.data
	
msg:	.asciiz		"Enter your name: /n"	# prompt for the user to enter name
hello:	.asciiz 	"Hello "		# used to display Hello user name
name:	.space		20			# space to save the name in memory
len:	.word		20			# max characters allowed in name


	.text

	.globl main

main:

	# Your code goes here
	la $a0, msg
	li $v0, 4
	syscall
	
	la $a0, name
	la $a1, len
	
	li $v0, 8
	syscall
	
	move $a1, $a0
	
	la $a0, hello
	li $v0, 4
	syscall
	
	move $a0, $a1
	
	li $v0, 4
	syscall

	# Normal termination
	li $v0, 10
	syscall
