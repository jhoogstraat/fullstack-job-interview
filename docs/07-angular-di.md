# 07 - Angular Dependency Injection (DI)

## Why DI matters in interviews

Dependency Injection is one of Angular's core concepts. Interviewers use it to check if you understand:

- how classes receive dependencies (instead of creating them manually)
- how to swap implementations (real vs test double)
- how Angular manages object lifetimes (scopes)

Short definition:

DI means "ask Angular for dependencies" instead of "newing dependencies yourself".

## DI building blocks (simple mental model)

- `Token`: what is requested (for example `ApiService` or `HttpClient`)
- `Provider`: how Angular should create/return it
- `Injector`: container that stores and resolves providers
- `Consumer`: class asking for dependency (component/service)

## How DI is configured in this project

### 1) Root providers in app config

File: `frontend-angular/src/app/app.config.ts`

```ts
export const appConfig: ApplicationConfig = {
  providers: [provideBrowserGlobalErrorListeners(), provideRouter(routes), provideHttpClient()]
};
```

What this does:

- registers router services globally
- registers `HttpClient` globally
- makes them available to anything in the app injector tree

### 2) Service registration with `providedIn: 'root'`

File: `frontend-angular/src/app/api.service.ts`

```ts
@Injectable({ providedIn: 'root' })
export class ApiService {
  private readonly http = inject(HttpClient);
}
```

Meaning:

- Angular creates one app-wide `ApiService` instance (singleton in root scope)
- `ApiService` itself requests `HttpClient` via DI

### 3) Component consumes service via `inject(...)`

File: `frontend-angular/src/app/app.ts`

```ts
export class App implements OnInit {
  private readonly apiService = inject(ApiService);
}
```

Meaning:

- component does not construct `ApiService`
- Angular resolves and injects it from the injector

## Runtime chain in this app

When `App` component starts:

1. `App` asks injector for `ApiService`.
2. Injector checks if `ApiService` exists in root; if not, creates it.
3. While creating `ApiService`, Angular sees it needs `HttpClient`.
4. Injector finds `HttpClient` provider from `provideHttpClient()`.
5. `ApiService` gets `HttpClient`, then `App` gets `ApiService`.

## Why this is better than manual `new`

Without DI, you would manually create dependencies and couple classes tightly.
With DI:

- classes are easier to test
- dependencies are centralized in providers
- swapping implementations is clean

## DI in tests (important interview topic)

File: `frontend-angular/src/app/app.spec.ts`

```ts
providers: [
  {
    provide: ApiService,
    useValue: {
      getBookings: () => of([]),
      getLoyaltyScore: () => of(...)
    }
  }
]
```

This overrides the normal `ApiService` provider with a fake object.

Why this is strong:

- unit test stays fast and deterministic
- no real HTTP calls
- you test component behavior, not backend/network

## `inject()` vs constructor injection

Both are valid in Angular.

Constructor style:

```ts
constructor(private apiService: ApiService) {}
```

`inject()` style (used here):

```ts
private readonly apiService = inject(ApiService);
```

Practical difference for interviews:

- constructor injection is traditional and very common
- `inject()` is modern, concise, and works well with standalone APIs

## Common DI mistakes beginners make

1. Forgetting to provide HTTP client:
   - fix: ensure `provideHttpClient()` is in app providers
2. Manually instantiating services with `new`:
   - fix: always let Angular inject services
3. Mixing integration concerns in unit tests:
   - fix: override providers with `useValue` test doubles
4. Not understanding scope:
   - root providers are app-wide singletons unless scoped differently

## Interview-ready answers from this repo

### "How is DI used in your Angular app?"

"`App` injects `ApiService`, and `ApiService` injects `HttpClient`. Both are resolved from Angular's injector. `HttpClient` is provided in `app.config.ts` via `provideHttpClient()`, and `ApiService` is registered as root-scoped with `@Injectable({ providedIn: 'root' })`."

### "How do you test DI-based components?"

"In `app.spec.ts` I override the `ApiService` provider using `useValue`, so the component receives a fake service. This isolates UI logic from network behavior and keeps unit tests deterministic."
