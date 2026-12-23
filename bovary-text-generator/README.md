# The 36th chapter of *Madame Bovary*

Flaubert's novel has 35 chapters. This program writes a 36th, by learning which words tend to follow each other in the original.

## Sample output

> Ils arrivèrent, en effet, ces fameux Comices ! Dès le matin de la solennité, tous les habitants, sur leurs portes, s'entretenaient des préparatifs ; on avait conduit Berthe chez madame Homais ; son époux en était intérieurement affligé, redoutant pour les organes de l'intellect les résultats possibles d'une pareille compression, et il s'échappait jusqu'à lui dire :
>
> — C'est bien, c'est bien ! dit Emma. Au revoir, mère Rolet !

## How it works

The text is modelled as a Markov chain of order 3: the next word depends only on the previous three.

1. **Learning.** The program reads the 35 chapters and records, for every group of three consecutive words, all the words that follow it.
2. **Writing.** Starting from an empty beginning, it draws the next word at random among those recorded, shifts the group by one word, and repeats until it draws the end of a chapter.

The data structures are written from scratch, without Java's collections:

- **`Node`, `WordList`:** linked lists of words, with insertion sort and merge sort
- **`Prefix`:** the group of three words, with its own hash function
- **`HMap`:** a hash table with chaining, which doubles in size when it is three quarters full

## Run it

```bash
javac -encoding UTF-8 -d out src/*.java
java -cp out Bovary
```

Run it from this folder, so that it finds the chapters in `bovary/`.

## Source of the text

The digital text of *Madame Bovary* comes from the [Association des Bibliophiles Universels](http://abu.cnam.fr/), copied by Vincent Maret. It is distributed under the ABU licence, included in [`bovary/license.txt`](bovary/license.txt).
