# Design Decisions

## Architecture
The project follows a layered design:
- **domain** — core logic (normalization, sorting, signature strategy).
- **io** — reading input and writing output.
- **utils** — supporting classes (grouping).

This separation improves maintainability and allows independent testing of each component.

## Signature Strategy
I used a pluggable `SignatureStrategy` interface.  
The default implementation sorts letters alphabetically (`SortedLettersSignatureStrategy`).  
This makes the design flexible: in future we can add a frequency-based signature, hash-based signature, etc.

## Data Structures
- `LinkedHashMap` — ensures predictable group order (words are grouped as they appear in the file).
- `ArrayList` — efficient appending of words.

## Libraries
- **Lombok** — to reduce boilerplate code (getters, setters, constructors).  
- **Maven Exec Plugin** — to run the program easily from the CLI.

## Maintainability
- Separation of concerns makes the program extensible.
- Unit tests can target the core grouping logic without involving file IO.

## Performance
- Sorting each word is acceptable for moderate input sizes.