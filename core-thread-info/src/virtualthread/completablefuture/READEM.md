In this example, the focus is on using CompletableFuture in an imperative programming style. When we call .join() or .get(), it introduces blocking behavior. However, since we're using virtual threads, this blocking only affects the virtual thread—the underlying platform (OS) thread is released during the wait.

This means we're able to leverage the simplicity of blocking code while still benefiting from the scalability typically associated with reactive programming. The platform thread doesn't remain idle during I/O operations—it can continue serving other tasks.

In a way, virtual threads + CompletableFuture give us reactive-like performance without the complexity of reactive APIs. Reactive programming, while powerful, is often harder to read, debug, and maintain, especially in large codebases.
