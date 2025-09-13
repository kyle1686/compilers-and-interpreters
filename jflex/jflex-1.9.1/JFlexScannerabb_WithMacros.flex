package scanner;

/**
 * This file defines a simple lexer for the compilers course 
 * which uses regEx for lexical token specifications
 */

import java.io.*;

%%
/* lexical functions */
/* 
 * This specifies that the class will be called Scanner and the function to get the next
 * token is called nextToken.  
 * Turn on line number and column number counting
 */

%class Scanner
%unicode
%line 
%column

%public
%function nextToken
/*  return String objects - the actual lexemes */
/*  returns the String "END: at end of file */
%type String
%eofval{
return "END";
%eofval}
/**
 * Pattern definitions
 */
Letter = [a-zA-Z]
Digit = [0-9]
Number = {Digit}+

Nature = {Letter}+" Nature"(\ )*
Ability = "Ability: "({Letter}|[\ -])*
TeraType = "Tera Type: "{Letter}*
Level = "Level: "{Number}+
EVs = "EVs: "
IVs = "IVs: "
HP = {Number}\ "HP"\ 
ATK = {Number}\ "Atk"\ 
DEF = {Number}\ "Def"\ 
SPATK = {Number}\ "SpA"\ 
SPDEF = {Number}\ "SpD"\ 
SPE = {Number}\ "Spe"\ 
Move = -\ ({Letter}|[-\ ])*
Name = {Letter}({Letter}|[\ -])*
Item = [@]\ ({Letter}|[\ -])*




%%
/**
 * lexical rules
 */

{EVs}       {return "==EVs==";}
{IVs}       {return "==IVs==";}
{Nature}    {return "Nature: " + yytext();}
{Move}      {return "Move: " + yytext().substring(2);}
{Item}      {return "Item: " + yytext().substring(2);}
{Level}     {return yytext();}
{Ability}   {return yytext();}
{TeraType}  {return yytext();}
{HP}        {return "HP: " + yytext();}
{ATK}       {return "Atk: " + yytext();}
{DEF}       {return "Def: " + yytext();}
{SPATK}     {return "SpA: " + yytext();}
{SPDEF}     {return "SpD: " + yytext();}
{SPE}       {return "Spe: " + yytext();}
{Name}      {return "Pokemon Name: " + yytext();}



[\ \t\b\f\r\n]+ 	{ /* eat whitespace */ }
[/]                 { /* eat slash */}
/*[-]                  { /* eat dash */}*/
.			{}

/* 
* Extra definitions for testing
* {Identifier}		{return "<Identifier:" + yytext()+">";}
*/